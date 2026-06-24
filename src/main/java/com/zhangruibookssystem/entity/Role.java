package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ROLES")
public class Role {

    @TableId(value = "ROLE_ID", type = IdType.AUTO)
    private Integer roleId;

    @TableField("ROLE_NAME")
    private String roleName;

    @TableField("ROLE_DESC")
    private String roleDesc;

}