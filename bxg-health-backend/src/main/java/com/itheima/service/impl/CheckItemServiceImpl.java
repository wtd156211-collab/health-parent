package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.mapper.CheckItemMapper;
import com.itheima.pojo.CheckItem;
import com.itheima.service.CheckItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CheckItemServiceImpl implements CheckItemService {

    @Autowired
    private CheckItemMapper checkItemMapper;

    @Override
    public Page<CheckItem> findPage(QueryPageBean queryPageBean) {
        PageHelper.startPage(queryPageBean.getCurrentPage(), queryPageBean.getPageSize());

        Page<CheckItem> page = checkItemMapper.findPage(queryPageBean);

        return page;
    }

    @Override
    public void add(CheckItem checkItem) {
        log.info("新增检查项：{}", checkItem);
        checkItemMapper.add(checkItem);
        log.info("新增检查项成功");
    }

    @Override
    public CheckItem findById(Integer id) {
        log.info("根据id查询检查项，id = {}", id);
        if (id == null || id <= 0) {
            log.warn("无效的id参数：{}", id);
            return null;
        }
        CheckItem checkItem = checkItemMapper.findById(id);
        log.info("查询结果：{}", checkItem);
        return checkItem;
    }

    @Override
    public void edit(CheckItem checkItem) {
        log.info("编辑检查项：{}", checkItem);
        checkItemMapper.edit(checkItem);
        log.info("编辑检查项成功");
    }

    @Override
    public void delete(Integer id) {
        log.info("删除检查项ID为{}", id);
        checkItemMapper.delete(id);
        log.info("删除检查项成功");
    }

    @Override
    public List<CheckItem> findAll() {
        log.info("查询所有检查项");
        List<CheckItem> checkItemList = checkItemMapper.findAll();
        return checkItemList;
    }
}