package com.qk.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

//import com.github.pagehelper.Page;
import com.qk.common.PageResult;
import com.qk.dto.BusinessPoolDto;
import com.qk.dto.BusinessQueryDto;
import com.qk.entity.Business;
import com.qk.entity.BusinessTrackRecord;
import com.qk.entity.Customer;
import com.qk.mapper.BusinessMapper;
import com.qk.mapper.BusinessTrackRecordMapper;
import com.qk.mapper.CustomerMapper;
import com.qk.service.BusinessServer;
import com.qk.utils.CurrentUserHoler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BusinessServerImpl extends ServiceImpl<BusinessMapper,Business> implements BusinessServer {

    @Autowired
    private BusinessMapper businessMapper;
    @Autowired
    private BusinessTrackRecordMapper businessTrackRecordMapper;
    @Autowired
    private CustomerMapper customerMapper;


    @Override
    public PageResult<Business> businessList(BusinessQueryDto businessQueryDto) {
        Page<Business> page = businessMapper.listBusiness(new Page<Business>(businessQueryDto.getPage(),businessQueryDto.getPageSize()),businessQueryDto);
        return new PageResult<>(page.getTotal(),page.getRecords());
    }

    @Override
    public Business getBusinessById(Integer id) {

        return businessMapper.getBusinessById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void trackBusiness(Business business) {
        business.setStatus(3);
        business.setUpdateTime(LocalDateTime.now());
        businessMapper.updateById(business);

        BusinessTrackRecord businessTrackRecord = new BusinessTrackRecord();
        businessTrackRecord.setBusinessId(business.getId());
        businessTrackRecord.setUserId(CurrentUserHoler.getCurrentUser());//当前用户登录的id
        businessTrackRecord.setTrackStatus(business.getTrackStatus());
        businessTrackRecord.setKeyItems(business.getKeyItems().toString());
        businessTrackRecord.setNextTime(business.getNextTime());
        businessTrackRecord.setRecord(business.getRecord());
        businessTrackRecord.setCreateTime(LocalDateTime.now());
        businessTrackRecord.setAssignName(business.getAssignName());
        businessTrackRecordMapper.insert(businessTrackRecord);

    }

    @Override
    public void backBusiness(Integer id) {
        Business business = businessMapper.selectById(id);
        business.setStatus(4);
        business.setUpdateTime(LocalDateTime.now());
        businessMapper.updateById(business);



    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void toCustomer(Integer id) {
        Business business = businessMapper.selectById(id);
        business.setUpdateTime(LocalDateTime.now());
        business.setStatus(5);
        businessMapper.updateById(business);

        Customer customer = new Customer();
        customer.setName(business.getName());
        customer.setPhone(business.getPhone());
        customer.setChannel(business.getChannel());
        customer.setGender(business.getGender());
        customer.setAge(business.getAge());
        customer.setWechat(business.getWechat());
        customer.setQq(business.getQq());
        customer.setDegree(business.getDegree());
        customer.setJobStatus(business.getJobStatus());
        customer.setSubject(business.getSubject());
        customer.setCourseId(business.getCourseId());
        customer.setBusinessId(business.getId());
        customer.setCreateTime(LocalDateTime.now());
        customer.setUpdateTime(LocalDateTime.now());

        customerMapper.insert(customer);




    }

    @Override
    public PageResult<Business> getBusinessPoolList(BusinessPoolDto businessPoolDto) {
        Page<Business> page = businessMapper.getBusinessPoolLists(new Page<Business>(businessPoolDto.getPage(),businessPoolDto.getPageSize()),businessPoolDto);
        return new PageResult<>(page.getTotal(),page.getRecords());
    }
}
