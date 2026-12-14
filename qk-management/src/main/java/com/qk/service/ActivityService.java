package com.qk.service;


import com.qk.common.PageResult;
import com.qk.entity.Activity;
import com.qk.entity.Course;

import java.util.List;

public interface ActivityService {


    PageResult<Activity> findByCondition(Integer channel, Integer type, Integer status, Integer page, Integer pageSize);

    void removeById(Integer id);

    void addActivity(Activity activity);

    Activity findById(Integer id);

    void updateActivity(Activity activity);

    List<Activity> findByType(Integer type);


}
