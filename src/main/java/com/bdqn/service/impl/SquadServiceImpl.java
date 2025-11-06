package com.bdqn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdqn.domain.po.Squad;
import com.bdqn.domain.vo.SquadUserVo;
import com.bdqn.mapper.SquadMapper;
import com.bdqn.service.ISquadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 小组表 服务实现类
 * </p>
 *
 * @author luo
 * @since 2025-11-06
 */
@Service
@RequiredArgsConstructor
public class SquadServiceImpl extends ServiceImpl<SquadMapper, Squad> implements ISquadService {

    private final SquadMapper squadMapper;
    @Override
    public List<SquadUserVo> queryByName(String name) {
        return squadMapper.queryByName(name);
    }

    @Override
    public List<SquadUserVo> queryMembersBySquadId(Long squadId) {
        return squadMapper.queryMembersBySquadId(squadId);
    }
}
