package com.zhangruibookssystem.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhangruibookssystem.entity.Book;
import com.zhangruibookssystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 图书列表分页显示
     */
    @GetMapping("/list")
    public String list(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                       Model model) {
        int pageSize = 8;
        Page<Book> page = bookService.getBookByPage(pageNum, pageSize);
        model.addAttribute("page", page);
        return "book_list";
    }
}