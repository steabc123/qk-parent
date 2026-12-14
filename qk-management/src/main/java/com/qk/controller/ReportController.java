package com.qk.controller;

import com.qk.common.Result;
import com.qk.entity.vo.OverviewVo;
import com.qk.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;
    @GetMapping("/overview")
    public Result getOverview(){
      OverviewVo vo =  reportService.overview();
      return Result.success(vo);
    }
}
