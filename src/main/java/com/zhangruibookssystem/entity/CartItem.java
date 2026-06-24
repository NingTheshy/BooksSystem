package com.zhangruibookssystem.entity;

import lombok.Data;

@Data
public class CartItem {

    private Integer bid;
    private String bookName;
    private String price;
    private String images;
    private Integer count;
    private Integer stock;

    public double getTotalPrice() {
        return Double.parseDouble(price) * count;
    }
}