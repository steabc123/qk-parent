package com.qk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.dto.CluePoolDto;
import com.qk.dto.ClueQueryDto;
import com.qk.entity.Clue;

public interface ClueService extends IService<Clue> {

    PageResult<Clue> listClues(ClueQueryDto clueQueryDto);

    void falseClue(Integer id, Integer reason, String remark);

    void toBusiness(Integer id);

    Clue getClueById(Integer id);

    void trackClue(Clue clue);

    PageResult<Clue> getCluePoolList(CluePoolDto cluePoolDto);
}
