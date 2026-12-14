package com.qk;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qk.entity.DeviceData;
import com.qk.mapper.DeviceDataMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * device_data 百万级数据导出测试
 *
 * 核心思路：
 * 1. 造数据：批量插入10万条测试数据
 * 2. 导出Excel：分页查询(每次5000条) + EasyExcel流式写入ExcelWriter
 *    每次只在内存中持有5000条数据，写完即释放，避免OOM
 */
@SpringBootTest
public class DeviceDataExportTest {

    @Autowired
    private DeviceDataMapper deviceDataMapper;

    // ======================== 造数据 ========================

    /**
     * 生成10万条测试数据，分批插入（每批1000条）
     */
    @Test
    public void generateMockData() {
        int total = 100_000;
        int batchSize = 1000;
        long start = System.currentTimeMillis();

        System.out.println("开始生成 " + total + " 条测试数据...");

        List<DeviceData> batch = new ArrayList<>(batchSize);
        for (int i = 1; i <= total; i++) {
            batch.add(buildMockDeviceData(i));
            if (batch.size() == batchSize) {
                batchInsert(batch);
                batch = new ArrayList<>(batchSize);
                if (i % 10000 == 0) {
                    System.out.println("已插入 " + i + " 条");
                }
            }
        }
        // 插入剩余数据
        if (!batch.isEmpty()) {
            batchInsert(batch);
        }

        long cost = System.currentTimeMillis() - start;
        System.out.println("数据生成完成！共 " + total + " 条，耗时 " + cost + "ms");
    }

    /**
     * 批量插入 - 使用MyBatis-Plus的insertBatchSomeColumn（需要自定义方法）
     * 这里用逐条insert批量提交的方式，效率也足够
     */
    private void batchInsert(List<DeviceData> list) {
        for (DeviceData data : list) {
            deviceDataMapper.insert(data);
        }
    }

    private DeviceData buildMockDeviceData(int index) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        DeviceData data = new DeviceData();

        data.setDeviceName("设备-" + String.format("%06d", index));
        data.setIotId("iot-" + UUID.randomUUID().toString().substring(0, 8));
        data.setNickname("备注-" + (index % 1000));
        data.setProductKey("pk-" + (r.nextInt(10) + 1));
        data.setProductName(randomProductName(r));
        data.setFunctionId(randomFunctionId(r));
        data.setAccessLocation("楼栋" + (r.nextInt(5) + 1) + "F" + (r.nextInt(20) + 1));
        data.setLocationType(r.nextInt(2));          // 0或1
        data.setPhysicalLocationType(r.nextInt(3));   // 0/1/2
        data.setDeviceDescription("位置描述-" + (index % 500));
        data.setDataValue(String.valueOf(r.nextInt(100) + r.nextDouble()));
        data.setAlarmTime(randomDateTime(r));
        data.setCreateTime(LocalDateTime.now());
        data.setUpdateTime(LocalDateTime.now());
        data.setCreateBy((long) (r.nextInt(10) + 1));
        data.setUpdateBy((long) (r.nextInt(10) + 1));
        data.setRemark("测试数据-" + index);

        return data;
    }

    private String randomProductName(ThreadLocalRandom r) {
        String[] names = {"智能温湿度计", "烟雾报警器", "门禁控制器", "摄像头", "智能电表",
                "水浸传感器", "燃气报警器", "红外探测器", "智能门锁", "环境监测仪"};
        return names[r.nextInt(names.length)];
    }

    private String randomFunctionId(ThreadLocalRandom r) {
        String[] funcs = {"temperature", "humidity", "smoke", "access", "camera",
                "electricity", "water", "gas", "infrared", "environment"};
        return funcs[r.nextInt(funcs.length)];
    }

    private LocalDateTime randomDateTime(ThreadLocalRandom r) {
        int year = 2024 + r.nextInt(2);   // 2024-2025
        int month = r.nextInt(12) + 1;
        int day = r.nextInt(28) + 1;
        int hour = r.nextInt(24);
        int minute = r.nextInt(60);
        int second = r.nextInt(60);
        return LocalDateTime.of(year, month, day, hour, minute, second);
    }

    // ======================== 导出Excel ========================

    /**
     * 核心：分页查询 + 流式写入Excel
     *
     * 原理：
     * - ExcelWriter 创建时不会把数据加载到内存，它只是一个写入器
     * - 每次调用 write() 只把当前批次的数据写入磁盘/输出流
     * - 每页查完、写完后，List 被GC回收，内存中始终只有一页数据
     *
     * 内存占用估算：
     * - 单条DeviceData ≈ 500字节
     * - 5000条 ≈ 2.5MB（一个分页的内存占用）
     * - 100万条总文件大小 ≈ 200-300MB（磁盘，不在内存中）
     */
    @Test
    public void exportByPagination() {
        String filePath = "E:/device_data_export_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) +
                ".xlsx";

        int pageSize = 5000;  // 每页查询条数
        long totalCount = deviceDataMapper.selectCount(null);
        long totalPages = (totalCount + pageSize - 1) / pageSize;

        System.out.println("总记录数: " + totalCount);
        System.out.println("每页条数: " + pageSize);
        System.out.println("总页数:   " + totalPages);
        System.out.println("导出文件: " + filePath);
        System.out.println("开始导出...");

        long startTime = System.currentTimeMillis();

        // 创建ExcelWriter（流式写入，不占内存）
        try (ExcelWriter excelWriter = EasyExcel.write(filePath, DeviceData.class).build()) {
            // 创建一个WriteSheet（所有数据写入同一个Sheet）
            WriteSheet writeSheet = EasyExcel.writerSheet("设备数据").build();

            // 分页查询 + 逐页写入
            for (int pageNum = 1; pageNum <= totalPages; pageNum++) {
                // 分页查询：每次只查pageSize条
                Page<DeviceData> page = new Page<>(pageNum, pageSize);
                LambdaQueryWrapper<DeviceData> wrapper = new LambdaQueryWrapper<>();
                wrapper.orderByAsc(DeviceData::getId);
                Page<DeviceData> result = deviceDataMapper.selectPage(page, wrapper);

                List<DeviceData> records = result.getRecords();
                if (records != null && !records.isEmpty()) {
                    // 流式写入当前批次数据
                    excelWriter.write(records, writeSheet);
                }

                // 打印进度
                if (pageNum % 10 == 0 || pageNum == totalPages) {
                    long exported = Math.min((long) pageNum * pageSize, totalCount);
                    System.out.printf("进度: %d / %d (%.1f%%)\n", exported, totalCount,
                            (double) exported / totalCount * 100);
                }

                // records在下次循环会被新查询覆盖，GC可回收
            }
        }
        // ExcelWriter.close() 会自动finish()，刷新缓冲区并关闭文件

        long cost = System.currentTimeMillis() - startTime;
        System.out.println("导出完成！耗时: " + cost + "ms (" + (cost / 1000) + "秒)");
        System.out.println("文件路径: " + filePath);
    }

    /**
     * 进阶版：带条件筛选的分页导出
     * 演示如何在分页导出中加入查询条件
     */
    @Test
    public void exportWithCondition() {
        String filePath = "E:/device_data_filtered_export.xlsx";
        int pageSize = 5000;

        // 筛选条件示例：只导出位置类型为"固定设备"的数据
        LambdaQueryWrapper<DeviceData> condition = new LambdaQueryWrapper<>();
        condition.eq(DeviceData::getLocationType, 1);

        Long totalCount = deviceDataMapper.selectCount(condition);
        long totalPages = (totalCount + pageSize - 1) / pageSize;

        System.out.println("筛选后总记录数: " + totalCount);
        System.out.println("开始导出...");

        long startTime = System.currentTimeMillis();

        try (ExcelWriter excelWriter = EasyExcel.write(filePath, DeviceData.class).build()) {
            WriteSheet writeSheet = EasyExcel.writerSheet("固定设备数据").build();

            for (int pageNum = 1; pageNum <= totalPages; pageNum++) {
                Page<DeviceData> page = new Page<>(pageNum, pageSize);
                // 复用同一个条件，按ID排序保证分页一致性
                condition.orderByAsc(DeviceData::getId);
                Page<DeviceData> result = deviceDataMapper.selectPage(page, condition);

                List<DeviceData> records = result.getRecords();
                if (records != null && !records.isEmpty()) {
                    excelWriter.write(records, writeSheet);
                }

                if (pageNum % 10 == 0 || pageNum == totalPages) {
                    long exported = Math.min((long) pageNum * pageSize, totalCount);
                    System.out.printf("进度: %d / %d (%.1f%%)\n", exported, totalCount,
                            (double) exported / totalCount * 100);
                }
            }
        }

        long cost = System.currentTimeMillis() - startTime;
        System.out.println("导出完成！耗时: " + cost + "ms");
    }

    /**
     * 性能优化版：使用SQL直接分页（基于ID范围查询，避免深度分页性能问题）
     *
     * 问题：传统的 LIMIT offset, size 在深分页时性能差
     *   例如：LIMIT 995000, 5000 → MySQL需要扫描前100万行再跳过
     *
     * 优化：用 id > lastMaxId 方式分页，每次只扫描需要的行
     *   例如：WHERE id > 995000 ORDER BY id LIMIT 5000
     */
    @Test
    public void exportByCursorPagination() {
        String filePath = "E:/device_data_cursor_export.xlsx";
        int pageSize = 5000;

        Long totalCount = deviceDataMapper.selectCount(null);
        System.out.println("总记录数: " + totalCount);
        System.out.println("使用游标分页（基于ID范围）导出...");
        System.out.println("文件路径: " + filePath);

        long startTime = System.currentTimeMillis();

        int exportedCount = 0;

        try (ExcelWriter excelWriter = EasyExcel.write(filePath, DeviceData.class).build()) {
            WriteSheet writeSheet = EasyExcel.writerSheet("设备数据").build();

            Long lastMaxId = 0L;
            int pageNum = 0;

            while (true) {
                pageNum++;
                // 基于ID的游标分页，深分页性能不衰减
                LambdaQueryWrapper<DeviceData> wrapper = new LambdaQueryWrapper<>();
                wrapper.gt(DeviceData::getId, lastMaxId)
                       .orderByAsc(DeviceData::getId)
                       .last("LIMIT " + pageSize);

                List<DeviceData> records = deviceDataMapper.selectList(wrapper);
                if (records == null || records.isEmpty()) {
                    break;
                }

                excelWriter.write(records, writeSheet);
                exportedCount += records.size();

                // 更新游标
                lastMaxId = records.get(records.size() - 1).getId();

                if (pageNum % 10 == 0) {
                    System.out.printf("进度: %d / %d (%.1f%%)\n",
                            exportedCount, totalCount,
                            (double) exportedCount / totalCount * 100);
                }

                // 如果本页不满，说明已经是最后一页
                if (records.size() < pageSize) {
                    break;
                }
            }

            System.out.printf("进度: %d / %d (100.0%%)\n", exportedCount, totalCount);
        }

        long cost = System.currentTimeMillis() - startTime;
        System.out.println("导出完成！总导出条数: " + exportedCount);
        System.out.println("耗时: " + cost + "ms (" + (cost / 1000) + "秒)");
    }
}
