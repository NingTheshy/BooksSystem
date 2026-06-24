package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("BOOKS")
public class Book {

    @TableId(value = "BID", type = IdType.AUTO)
    private Integer bid;

    @TableField("BOOKNAME")
    private String bookName;

    @TableField("B_PRICE")
    private String bPrice;

    @TableField("IMAGE")
    private String images;

    @TableField("STOCK")
    private Integer stock;
}