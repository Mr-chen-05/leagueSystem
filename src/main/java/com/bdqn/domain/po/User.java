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
 * 人员表
 * @TableName user
 */
@TableName(value ="user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {
    /**
     * 人员编号
     */
    @TableId(value = "Id", type = IdType.AUTO)
    private Long id;

    /**
     * 名称
     */
    @TableField(value = "nick_name")
    private String nickName;

    /**
     * 性别
     */
    @TableField(value = "Gender")
    private String gender;

    /**
     * 年龄
     */
    @TableField(value = "Age")
    private Integer age;

    /**
     * 小组编号
     */
    @TableField(value = "Squad_id")
    private Long squadId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


}