package com.zhangruibookssystem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhangruibookssystem.entity.Book;
import com.zhangruibookssystem.mapper.BookMapper;
import com.zhangruibookssystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public Page<Book> getBookByPage(int pageNum, int pageSize) {
        Page<Book> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Book> wrapper = new QueryWrapper<>();
        wrapper.orderByAsc("BID");
        return bookMapper.selectPage(page, wrapper);
    }
}