package com.bdqn.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 小组表
 * @TableName squad
 */
@TableName(value ="squad")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Squad implements Serializable {
    /**
     * 小组编号
     */
    @TableId(value = "Id", type = IdType.AUTO)
    private Long id;

    /**
     * 小组名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 成员数量
     */
    @TableField(value = "num")
    private Integer num;

    /**
     * 积分
     */
    @TableField(value = "integral")
    private Integer integral;

    /**
     * 口号
     */
    @TableField(value = "slogan")
    private String slogan;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


}