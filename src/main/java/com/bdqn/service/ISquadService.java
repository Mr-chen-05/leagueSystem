package com.bdqn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdqn.domain.po.Squad;
import com.bdqn.domain.vo.SquadUserVo;

import java.util.List;

/**
 * <p>
 * 小组表 服务类
 * </p>
 *
 * @author luo
 * @since 2025-11-06
 */
public interface ISquadService extends IService<Squad> {

    List<SquadUserVo> queryByName(String name);

    /**
     * 根据小组ID查询成员信息
     */
    List<SquadUserVo> queryMembersBySquadId(Long squadId);
}
