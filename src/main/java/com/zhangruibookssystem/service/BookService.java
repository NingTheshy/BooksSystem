package com.zhangruibookssystem.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhangruibookssystem.entity.Book;

public interface BookService {

    /**
     * 分页查询图书列表
     */
    Page<Book> getBookByPage(int pageNum, int pageSize);
}