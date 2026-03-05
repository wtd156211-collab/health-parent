package com.itheima.service;

import com.github.pagehelper.Page;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.pojo.CheckItem;

import java.util.List;

public interface CheckItemService {
    Page<CheckItem> findPage(QueryPageBean queryPageBean);

    void add(CheckItem checkItem);

    CheckItem findById(Integer id);

    void edit(CheckItem checkItem);

    void delete(Integer id);

    List<CheckItem> findAll();
}