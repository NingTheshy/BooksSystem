package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("PERMISSIONS")
public class Permission {

    @TableId(value = "PERM_ID", type = IdType.AUTO)
    private Integer permId;

    @TableField("PERM_CODE")
    private String permCode;

    @TableField("PERM_NAME")
    private String permName;

    @TableField("MODULE")
    private String module;

}