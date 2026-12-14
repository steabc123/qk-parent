package com.qk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qk.dto.CluePoolDto;
import com.qk.dto.ClueQueryDto;
import com.qk.entity.Clue;
import com.qk.entity.vo.OverviewVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ClueMapper extends BaseMapper<Clue> {
    Page<Clue> listClues(Page<Clue> cluePage, ClueQueryDto clueQueryDto);

    Clue getClueById(Integer id);

    Page<Clue> getCluePoolLists(Page<Clue> objectPage, CluePoolDto cluePoolDto);

    OverviewVo countClue();
}
