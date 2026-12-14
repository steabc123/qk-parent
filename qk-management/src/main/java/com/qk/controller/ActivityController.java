package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Activity;
import com.qk.service.ActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin
@Slf4j
@RequestMapping("/activities")
@RestController
public class ActivityController {
    @Autowired
    private ActivityService activityService;

    @GetMapping
    public Result findByCondition(Integer channel, Integer type, Integer status, @RequestParam(defaultValue = "1") Integer page,@RequestParam(defaultValue = "10") Integer pageSize){
        log.info("活动列表查询: channel{},type={},status={},page={},pageSize={}",channel,type,status,page,pageSize);
        PageResult<Activity> pageResult = activityService.findByCondition(channel,type,status,page,pageSize);
        return Result.success(pageResult);

    }

    @DeleteMapping("/{id}")
    public Result removeById(@PathVariable Integer id){
        log.info("删除活动{}",id);
        activityService.removeById(id);
        return Result.success();
    }

    @PostMapping
    public Result addActivity(@RequestBody Activity activity){
        log.info("新增活动{}",activity);
        activityService.addActivity(activity);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("查询活动id为{}",id+"的用户");
        Activity activity = activityService.findById(id);
        return Result.success(activity);
    }

    @PutMapping
    public Result updateActivity(@RequestBody Activity activity){
        log.info("修改活动{}",activity);
        activityService.updateActivity(activity);
        return Result.success();
    }

    @GetMapping("/type/{type}")
    public Result findByType(@PathVariable Integer type){
        log.info("查询活动类型为{}",type);
        List<Activity> activityList = activityService.findByType(type);
        return Result.success(activityList);
    }

}
