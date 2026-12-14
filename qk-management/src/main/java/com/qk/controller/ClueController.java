package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.CluePoolDto;
import com.qk.dto.ClueQueryDto;
import com.qk.dto.MarkFalseClueDto;
import com.qk.entity.Clue;
import com.qk.service.ClueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@Slf4j
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;

    /**
     * 添加线索
     * @param clue
     * @return
     */
    @PostMapping
    public Result addClue(@RequestBody Clue clue){
        log.info("添加线索: {}", clue);
        clue.setStatus(1);
        clue.setCreateTime(LocalDateTime.now());

        clueService.save(clue);
        return Result.success();
    }

    /**
     * 分页查询列表
     * @param clueQueryDto
     * @return
     */

    @GetMapping
    public Result listClues(ClueQueryDto clueQueryDto){
        log.info("分页查询线索列表: {}", clueQueryDto);
        PageResult<Clue> pageResult = clueService.listClues(clueQueryDto);
        return Result.success(pageResult);
    }

    /**
     * 线索分配
     * @param clueId
     * @param userId
     * @return
     */
    @PutMapping("/assign/{clueId}/{userId}")
    public Result assignClue(@PathVariable Integer clueId,@PathVariable Integer userId){
        log.info("分配线索: clueId={}, userId={}", clueId, userId);
        Clue clue = new Clue();
        clue.setId(clueId);
        clue.setStatus(2);
        clue.setUserId(userId);
        clue.setUpdateTime(LocalDateTime.now());

        clueService.updateById(clue);
        return Result.success();
    }

    /**
     * 伪线索处理
     * @param id
     * @param markFalseClueDto
     * @return
     */
    @PutMapping("/false/{id}")
    public Result falseClue(@PathVariable Integer id, @RequestBody MarkFalseClueDto markFalseClueDto){
        log.info("标记线索为虚假: id={}, reason={}", id, markFalseClueDto.getReason());
        clueService.falseClue(id,markFalseClueDto.getReason(),markFalseClueDto.getRemark());
        return Result.success();

    }

    /**
     * 转商机处理
     * @param id
     * @return
     */
    @PutMapping("/toBusiness/{id}")
    public Result toBusiness(@PathVariable Integer id){
        log.info("线索转商机: id={}", id);
        clueService.toBusiness(id);
        return Result.success();

    }

    /**
     * 根据ID查询
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getClueById(@PathVariable Integer id){
        log.info("查询线索详情: id={}", id);
        Clue clue = clueService.getClueById(id);
        return Result.success(clue);
    }

    /**
     * 线索跟进
     * @param clue
     * @return
     */
    @PutMapping
    public Result trackClue(@RequestBody Clue clue){
        log.info("跟进线索: {}", clue);
        clueService.trackClue(clue);
        return Result.success();
    }

    /**
     * 线索池列表查询
     * @param cluePoolDto
     * @return
     */
    @GetMapping("/pool")
    public Result getCluePoolList(CluePoolDto cluePoolDto){
        PageResult<Clue> pageResult = clueService.getCluePoolList(cluePoolDto);
        return Result.success(pageResult);

    }

}
