package com.qk.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * device_data表实体类（测试用）
 * 同时支持MyBatis-Plus映射和EasyExcel导出
 */
@Data
@TableName("device_data")
public class DeviceData {

    @TableId(type = IdType.AUTO)
    @ExcelProperty("ID")
    @ColumnWidth(12)
    private Long id;

    @ExcelProperty("设备名称")
    @ColumnWidth(20)
    private String deviceName;

    @ExcelProperty("设备ID")
    @ColumnWidth(25)
    private String iotId;

    @ExcelProperty("备注名称")
    @ColumnWidth(15)
    private String nickname;

    @ExcelProperty("产品Key")
    @ColumnWidth(20)
    private String productKey;

    @ExcelProperty("产品名称")
    @ColumnWidth(20)
    private String productName;

    @ExcelProperty("功能名称")
    @ColumnWidth(15)
    private String functionId;

    @ExcelProperty("接入位置")
    @ColumnWidth(15)
    private String accessLocation;

    @ExcelProperty("位置类型")
    @ColumnWidth(12)
    private Integer locationType;

    @ExcelProperty("物理位置类型")
    @ColumnWidth(14)
    private Integer physicalLocationType;

    @ExcelProperty("位置备注")
    @ColumnWidth(15)
    private String deviceDescription;

    @ExcelProperty("数据值")
    @ColumnWidth(12)
    private String dataValue;

    @ExcelProperty("上报时间")
    @ColumnWidth(20)
    private LocalDateTime alarmTime;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    private LocalDateTime createTime;

    @ExcelProperty("更新时间")
    @ColumnWidth(20)
    private LocalDateTime updateTime;

    @ExcelProperty("创建人ID")
    @ColumnWidth(12)
    private Long createBy;

    @ExcelProperty("更新人ID")
    @ColumnWidth(12)
    private Long updateBy;

    @ExcelProperty("备注")
    @ColumnWidth(20)
    private String remark;
}
