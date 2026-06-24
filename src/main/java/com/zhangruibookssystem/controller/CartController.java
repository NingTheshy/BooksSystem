package com.zhangruibookssystem.controller;

import com.zhangruibookssystem.entity.Book;
import com.zhangruibookssystem.entity.CartItem;
import com.zhangruibookssystem.mapper.BookMapper;
import com.zhangruibookssystem.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private OrderService orderService;

    /**
     * 添加图书到购物车
     */
    @GetMapping("/add")
    public String add(@RequestParam Integer bid,
                      @RequestParam(defaultValue = "1") Integer count,
                      HttpSession session,
                      RedirectAttributes redirectAttributes) {
        Book book = bookMapper.selectById(bid);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "图书不存在");
            return "redirect:/book/list";
        }

        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        CartItem item = cart.get(bid);
        if (item != null) {
            // 已存在，增加数量
            item.setCount(item.getCount() + count);
        } else {
            item = new CartItem();
            item.setBid(book.getBid());
            item.setBookName(book.getBookName());
            item.setPrice(book.getBPrice());
            item.setImages(book.getImages());
            item.setCount(count);
            item.setStock(book.getStock());
        }

        cart.put(bid, item);
        session.setAttribute("cart", cart);
        redirectAttributes.addFlashAttribute("message", "《" + book.getBookName() + "》已加入购物车");
        return "redirect:/book/list";
    }

    /**
     * 查看购物车
     */
    @GetMapping("/view")
    public String view(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");

        double totalPrice = 0;
        if (cart != null) {
            for (CartItem item : cart.values()) {
                totalPrice += item.getTotalPrice();
            }
        }

        model.addAttribute("cart", cart);
        model.addAttribute("totalPrice", String.format("%.2f", totalPrice));
        return "cart";
    }

    /**
     * 修改购物车项数量
     */
    @PostMapping("/update")
    public String update(@RequestParam Integer bid,
                         @RequestParam Integer count,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart != null) {
            CartItem item = cart.get(bid);
            if (item != null) {
                if (count <= 0) {
                    cart.remove(bid);
                } else {
                    item.setCount(count);
                }
            }
        }

        session.setAttribute("cart", cart);
        return "redirect:/cart/view";
    }

    /**
     * 删除购物车项
     */
    @GetMapping("/delete")
    public String delete(@RequestParam Integer bid,
                         HttpSession session) {
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart != null) {
            cart.remove(bid);
        }

        session.setAttribute("cart", cart);
        return "redirect:/cart/view";
    }

    /**
     * 提交购物车，生成订单
     */
    @PostMapping("/submit")
    public String submit(Principal principal,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        if (principal == null) {
            return "redirect:/user/login";
        }

        String username = principal.getName();
        @SuppressWarnings("unchecked")
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "购物车为空，无法提交订单");
            return "redirect:/cart/view";
        }

        orderService.submitCart(username);
        redirectAttributes.addFlashAttribute("message", "订单提交成功");
        return "redirect:/order/list";
    }
}