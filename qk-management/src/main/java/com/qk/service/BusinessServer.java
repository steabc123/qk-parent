package com.qk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.dto.BusinessPoolDto;
import com.qk.dto.BusinessQueryDto;
import com.qk.entity.Business;

public interface BusinessServer extends IService<Business> {


    PageResult<Business> businessList(BusinessQueryDto businessQueryDto);

    Business getBusinessById(Integer id);

    void trackBusiness(Business business);

    void backBusiness(Integer id);

    void toCustomer(Integer id);


    PageResult<Business> getBusinessPoolList(BusinessPoolDto businessPoolDto);
}
