package com.zhangruibookssystem.controller;

import com.zhangruibookssystem.entity.Order;
import com.zhangruibookssystem.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 查看当前用户的订单列表
     */
    @GetMapping("/list")
    public String list(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/user/login";
        }

        String username = principal.getName();

        // 查询用户的所有订单
        List<Order> orders = orderService.getOrdersByUsername(username);

        // 将订单与订单明细关联（含图书名称）
        List<Map<String, Object>> orderList = new ArrayList<>();
        for (Order order : orders) {
            Map<String, Object> orderMap = new HashMap<>();
            orderMap.put("order", order);

            List<Map<String, Object>> items = orderService.getOrderItemsWithBookName(order.getOid());
            orderMap.put("items", items);

            // 计算订单总价
            double orderTotal = 0;
            for (Map<String, Object> item : items) {
                String totalPrice = (String) item.get("totalPrice");
                if (totalPrice != null) {
                    orderTotal += Double.parseDouble(totalPrice);
                }
            }
            orderMap.put("orderTotal", String.format("%.2f", orderTotal));

            orderList.add(orderMap);
        }

        model.addAttribute("orderList", orderList);
        return "orderList";
    }
}