package com.zhangruibookssystem.service;

import com.zhangruibookssystem.entity.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {

    /**
     * 提交购物车，生成订单
     * @param username 用户名
     * @return 生成的订单
     */
    Order submitCart(String username);

    /**
     * 查询用户的所有订单
     */
    List<Order> getOrdersByUsername(String username);

    /**
     * 根据订单ID查询订单明细（含图书名称）
     * @param oid 订单ID
     * @return 订单明细列表
     */
    List<Map<String, Object>> getOrderItemsWithBookName(Integer oid);
}