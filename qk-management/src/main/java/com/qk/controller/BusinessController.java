package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.BusinessPoolDto;
import com.qk.dto.BusinessQueryDto;
import com.qk.entity.Business;
import com.qk.service.BusinessServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/businesses")
public class BusinessController {
    @Autowired
    private BusinessServer businessServer;

    /**
     * 添加商机
     * @param business
     * @return
     */
    @PostMapping
    public Result addBusiness(@RequestBody Business business){
        log.info("添加商机: {}", business);
        business.setStatus(1);
        business.setCreateTime(LocalDateTime.now());
        business.setUpdateTime(LocalDateTime.now());

        businessServer.save(business);
        return Result.success();

    }

    /**
     * 分页查询商机列表
     * @param businessQueryDto
     * @return
     */
    @GetMapping
    public Result businessList(BusinessQueryDto businessQueryDto){
        log.info("分页查询商机列表: {}", businessQueryDto);
        PageResult<Business> pageResult = businessServer.businessList(businessQueryDto);
        return Result.success(pageResult);
    }

    /**
     * 商机分配
     * @param businessId
     * @param userId
     * @return
     */
    @PutMapping("/assign/{businessId}/{userId}")
    public Result assignBusiness(@PathVariable Integer businessId ,@PathVariable Integer userId){
        log.info("分配商机: businessId={}, userId={}", businessId, userId);
        Business business = new Business();
        business.setStatus(2);
        business.setId(businessId);
        business.setUserId(userId);
        business.setUpdateTime(LocalDateTime.now());

        businessServer.updateById(business);
        return Result.success();
    }

    /**
     * 根据ID查询回显
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getBusinessById(@PathVariable Integer id){
        log.info("查询商机详情: id={}", id);
        Business business = businessServer.getBusinessById(id);
        return Result.success(business);

    }

    /**
     * 商机跟进
     * @param business
     * @return
     */
    @PutMapping
    public Result trackBusiness(@RequestBody Business business){
        log.info("跟进商机: {}", business);
        businessServer.trackBusiness(business);
        return Result.success();
    }

    /**
     * 踢回公海
     * @param id
     * @return
     */
    @PutMapping("/back/{id}")
    public Result backBusiness(@PathVariable Integer id){
        log.info("踢回公海: id={}", id);
        businessServer.backBusiness(id);
        return Result.success();
    }

    /**
     * 转客户实现
     * @param id
     * @return
     */
    @PostMapping("toCustomer/{id}")
    public Result toCustomer(@PathVariable Integer id){
        log.info("转客户实现: id={}", id);
        businessServer.toCustomer(id);
        return Result.success();
    }

    @GetMapping("/pool")
    public Result getBusinessPoolList(BusinessPoolDto businessPoolDto){
        PageResult<Business> pageResult = businessServer.getBusinessPoolList(businessPoolDto);
        return Result.success(pageResult);
    }

}
