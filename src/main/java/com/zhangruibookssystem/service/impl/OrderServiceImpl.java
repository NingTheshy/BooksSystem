package com.zhangruibookssystem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhangruibookssystem.entity.Book;
import com.zhangruibookssystem.entity.CartItem;
import com.zhangruibookssystem.entity.Item;
import com.zhangruibookssystem.entity.Order;
import com.zhangruibookssystem.mapper.BookMapper;
import com.zhangruibookssystem.mapper.ItemMapper;
import com.zhangruibookssystem.mapper.OrderMapper;
import com.zhangruibookssystem.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private HttpSession session;

    @Override
    @Transactional
    public Order submitCart(String username) {
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            return null;
        }

        // 创建订单
        Order order = new Order();
        order.setUsername(username);
        orderMapper.insert(order);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String now = sdf.format(new Date());

        // 创建订单明细
        for (CartItem cartItem : cart.values()) {
            Item item = new Item();
            item.setOid(order.getOid());
            item.setBid(cartItem.getBid());
            item.setCreateDate(now);
            item.setCount(cartItem.getCount());
            item.setPrice(cartItem.getPrice());
            item.setTotalPrice(String.format("%.2f", cartItem.getTotalPrice()));
            itemMapper.insert(item);

            // 扣减库存
            Book book = bookMapper.selectById(cartItem.getBid());
            if (book != null) {
                book.setStock(book.getStock() - cartItem.getCount());
                bookMapper.updateById(book);
            }
        }

        // 清空购物车
        session.removeAttribute("cart");

        return order;
    }

    @Override
    public List<Order> getOrdersByUsername(String username) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("USERNAME", username);
        wrapper.orderByDesc("OID");
        return orderMapper.selectList(wrapper);
    }

    @Override
    public List<Map<String, Object>> getOrderItemsWithBookName(Integer oid) {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.eq("OID", oid);
        List<Item> items = itemMapper.selectList(wrapper);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Item item : items) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("iid", item.getIid());
            map.put("oid", item.getOid());
            map.put("bid", item.getBid());
            map.put("createDate", item.getCreateDate());
            map.put("count", item.getCount());
            map.put("price", item.getPrice());
            map.put("totalPrice", item.getTotalPrice());

            Book book = bookMapper.selectById(item.getBid());
            map.put("bookName", book != null ? book.getBookName() : "未知图书");

            result.add(map);
        }
        return result;
    }
}