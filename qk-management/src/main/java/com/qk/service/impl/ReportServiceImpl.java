package com.qk.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ObjectUtil;
import com.qk.entity.vo.OverviewVo;
import com.qk.mapper.BusinessMapper;
import com.qk.mapper.ClueMapper;
import com.qk.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private ClueMapper clueMapper;
    @Autowired
    private BusinessMapper businessMapper;

    @Autowired
    private RedisTemplate<Object,Object> redisTemplate;
    @Override
    public OverviewVo overview() {
        //查询Redis缓存,value用String，因为只是存进去再取出来，没有任何修改操作
        OverviewVo dataOverview = (OverviewVo) redisTemplate.opsForValue().get("DATA_OVERVIEW");
        if(!ObjectUtil.isNull(dataOverview)){
            return dataOverview;
        }
        OverviewVo clueVo = clueMapper.countClue();
        OverviewVo businessVo = businessMapper.countClue();
        //BeanUtils.copyProperties(businessVo,clueVo,"clueTotal","clueWaitAllot","clueWaitFollow","clueFollowing","clueFalse","clueConvertBusiness");
        BeanUtil.copyProperties(businessVo,clueVo, CopyOptions.create().setIgnoreNullValue(true));
       // return clueVo;
        //存入Redis缓存
        redisTemplate.opsForValue().set("DATA_OVERVIEW",clueVo,5, TimeUnit.MINUTES);
        return clueVo;

    }
}
