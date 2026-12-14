package com.qk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qk.dto.BusinessPoolDto;
import com.qk.dto.BusinessQueryDto;
import com.qk.entity.Business;
import com.qk.entity.vo.OverviewVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BusinessMapper extends BaseMapper<Business> {


    Page<Business> listBusiness(Page<Business> businessPage, BusinessQueryDto businessQueryDto);

    Business getBusinessById(Integer id);

    Page<Business> getBusinessPoolLists(Page<Business> businessPage, BusinessPoolDto businessPoolDto);

    OverviewVo countClue();
}
