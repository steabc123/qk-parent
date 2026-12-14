package com.qk.service.impl;

import ch.qos.logback.classic.spi.EventArgUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qk.common.PageResult;
import com.qk.dto.CluePoolDto;
import com.qk.dto.ClueQueryDto;
import com.qk.entity.Business;
import com.qk.entity.Clue;
import com.qk.entity.ClueTrackRecord;
import com.qk.exception.BusinessException;
import com.qk.mapper.BusinessMapper;
import com.qk.mapper.ClueMapper;
import com.qk.mapper.ClueTrackRecordMapper;
import com.qk.service.ClueService;
import com.qk.utils.CurrentUserHoler;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ClueServiceImpl extends ServiceImpl<ClueMapper, Clue> implements ClueService {
    @Autowired
    private ClueMapper clueMapper;
    @Autowired
    private ClueTrackRecordMapper clueTrackRecordMapper;
    @Autowired
    private BusinessMapper businessMapper;

    @Override
    public PageResult<Clue> listClues(ClueQueryDto clueQueryDto) {
        //方法名(Ipage page ,查询条件参数)
        Page<Clue> page = clueMapper.listClues(new Page<Clue>(clueQueryDto.getPage(), clueQueryDto.getPageSize()), clueQueryDto);

        /*Page<Clue> page = new Page<>(clueQueryDto.getPage(), clueQueryDto.getPageSize());
        clueMapper.selectClues(page,clueDto);
        PageResult<Clue> result = new PageResult<>();
        result.setTotal(page.getTotal());
        result.setRows(page.getRecords());
        return result;*/

        return new PageResult<>(page.getTotal(),page.getRecords());
    }

    @Override
    public void falseClue(Integer id, Integer reason, String remark) {
        Clue clue = clueMapper.selectById(id);

        clue.setStatus(4);
        clue.setUpdateTime(LocalDateTime.now());
        clueMapper.updateById(clue);

        ClueTrackRecord clueTrackRecord = new ClueTrackRecord();
        clueTrackRecord.setClueId(id);
        clueTrackRecord.setUserId(clue.getUserId());
        clueTrackRecord.setType(0);
        clueTrackRecord.setFalseReason(reason);
        clueTrackRecord.setRecord(remark);
        clueTrackRecord.setCreateTime(LocalDateTime.now());

        clueTrackRecordMapper.insert(clueTrackRecord);


    }

    @Override
    public void toBusiness(Integer id) {
        Clue clue = clueMapper.selectById(id);
        if (clue == null){
            throw new BusinessException("线索不存在");
        }
        clue.setStatus(5);
        clue.setUpdateTime(LocalDateTime.now());
        clueMapper.updateById(clue);

        Business business = new Business();
        /*business.setName(clue.getName());
        business.setPhone(clue.getPhone());
        business.setGender(clue.getGender());
        business.setAge(clue.getAge());
        business.setWechat(clue.getWechat());
        business.setQq(clue.getQq());
        business.setSubject(clue.getSubject());
        business.setChannel(clue.getChannel());
        */
        //属性进行比对
        BeanUtils.copyProperties(clue,business);

        //business.setClueId(clue.getId());

        business.setCreateTime(LocalDateTime.now());
        business.setUpdateTime(LocalDateTime.now());
        business.setStatus(1);
        business.setClueId(id);
        business.setNextTime(null);
        business.setUserId(null);
        businessMapper.insert(business);



    }

    @Override
    public Clue getClueById(Integer id) {
       /*
       方案一：分步查询，再组合
       第一步：现根据id查询线索数据：Clue对象
       select * from clue where id = ？
       第二步：根据线索id查询线索记录数据：List<ClueTrackRecord> list
       select
            t1.*,t2.name as assignName
        from clue_track_record t1
        left join user t2 on t1.user_id = t2.id
        where t1.clue_id = 1;

          Clue clue = clueMapper.selectById(id);
        List<ClueTrackRecord> list = clueTrackRecordMapper.selectById(id);
        clue.setTrackRecords(list);

       方案二：整体查询，通过一个sql搞定
       select
            t1.*,t2.*,t3.name as assignName
        from clue t1
        left join clue_track_record t2 on t1.id = t2.clue_id
        left join user t3 on t2.user_id = t3.id
        where t1.id = 1;
        -->clue t1 clue_track_record t2 -->t1.id = t2.clue_id
        -->clue_track_record t2 user t3 -->t2.user_id = t3.id

        */
        return clueMapper.getClueById(id);




    }

    @Transactional(rollbackFor = Exception.class)//默认只对RuntimeException运行时异常进行回滚，如果抛出的是编译的异常是不会进行回滚的
    @Override
    public void trackClue(Clue clue) {
        clue.setStatus(3);
        clue.setUpdateTime(LocalDateTime.now());
        clueMapper.updateById(clue);

        ClueTrackRecord clueTrackRecord = new ClueTrackRecord();
        clueTrackRecord.setClueId(clue.getId());
        clueTrackRecord.setUserId(CurrentUserHoler.getCurrentUser());//当前登录用户的id
        clueTrackRecord.setSubject(clue.getSubject());
        clueTrackRecord.setLevel(clue.getLevel());
        clueTrackRecord.setRecord(clue.getRecord());
        clueTrackRecord.setNextTime(clue.getNextTime());
        clueTrackRecord.setType(1);
        clueTrackRecord.setCreateTime(LocalDateTime.now());
        clueTrackRecordMapper.insert(clueTrackRecord);
    }

    @Override
    public PageResult<Clue> getCluePoolList(CluePoolDto cluePoolDto) {
        Page<Clue> cluePoolPage = clueMapper.getCluePoolLists (new Page<>(cluePoolDto.getPage(), cluePoolDto.getPageSize()),cluePoolDto);
        return new PageResult<>(cluePoolPage.getTotal(),cluePoolPage.getRecords());
    }
}
