package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ROLE_PERMS")
public class RolePermission {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField("ROLE_ID")
    private Integer roleId;

    @TableField("PERM_ID")
    private Integer permId;

}