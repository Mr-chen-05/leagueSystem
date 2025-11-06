package com.bdqn.mapper;

import com.bdqn.domain.po.Squad;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdqn.domain.vo.SquadUserVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 小组表 Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2025-11-06
 */
public interface SquadMapper extends BaseMapper<Squad> {

    List<SquadUserVo> queryByName(@Param("name") String name);

    /**
     * 根据小组ID查询成员信息
     */
    List<SquadUserVo> queryMembersBySquadId(@Param("squadId") Long squadId);
}
