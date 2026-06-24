package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ITEMS")
public class Item {

    @TableId(value = "IID", type = IdType.AUTO)
    private Integer iid;

    private Integer oid;

    private Integer bid;

    @TableField("CREATEDATE")
    private String createDate;

    private Integer count;

    private String price;

    @TableField("TOTAL_PRICE")
    private String totalPrice;

}