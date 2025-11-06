package com.bdqn.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SquadUserVo {
    private static final long serialVersionUID = 1L;

    private Long Id;

    private String name;

    private Integer num;

    private Integer integral;

    private String slogan;

    private Long userId;

    private String nickName;

    private String Gender;

    private Integer Age;

    private Long squadId;

}
