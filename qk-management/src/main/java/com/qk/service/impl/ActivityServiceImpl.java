package com.qk.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.entity.Activity;
import com.qk.entity.Course;
import com.qk.mapper.ActivityMapper;
import com.qk.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private ActivityMapper activityMapper;

    @Override
    public PageResult<Activity> findByCondition(Integer channel, Integer type, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<Activity> activities = activityMapper.selectByCondition(channel, type, status);
        PageInfo<Activity> activityPageInfo = new PageInfo<>(activities);

        return new PageResult<>(activityPageInfo.getTotal(),activityPageInfo.getList());
    }

    @Override
    public void removeById(Integer id) {
        activityMapper.deleteById(id);
    }

    @Override
    public void addActivity(Activity activity) {
        activity.setCreateTime(LocalDateTime.now());
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.insertActivity(activity);
    }

    @Override
    public Activity findById(Integer id) {
        return activityMapper.selectById(id);
    }

    @Override
    public void updateActivity(Activity activity) {
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.updateActivity(activity);
    }

    @Override
    public List<Activity> findByType(Integer type) {
        return activityMapper.selectByType(type);
    }


}
