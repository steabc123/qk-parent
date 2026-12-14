package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.CustomerDto;
import com.qk.entity.Customer;
import com.qk.mapper.CustomerMapper;
import com.qk.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@Slf4j
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private CustomerMapper customerMapper;

    /**
     * 列表查询
     * @param customerDto
     * @return
     */
    @GetMapping
    public Result getCustomerList(CustomerDto customerDto){
        PageResult<Customer> result = customerService.getCustomerList(customerDto);
        return Result.success(result);
    }

    /**
     * 新增客户
     * @param customer
     * @return
     */
    @PostMapping
    public Result addCustomer(@RequestBody Customer customer){
        customer.setCreateTime(LocalDateTime.now());
        customer.setUpdateTime(LocalDateTime.now());
        customerService.save(customer);
        return Result.success();
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        Customer customer = customerService.getById(id);
        return Result.success(customer);
    }

    /**
     * 修改客户
     * @param customer
     * @return
     */
    @PutMapping
    public Result updateById(@RequestBody Customer customer){
        customer.setUpdateTime(LocalDateTime.now());
        customerService.updateById(customer);
        return Result.success();
    }


}
