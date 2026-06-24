package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ORDERS")
public class Order {

    @TableId(value = "OID", type = IdType.AUTO)
    private Integer oid;

    private String username;

}