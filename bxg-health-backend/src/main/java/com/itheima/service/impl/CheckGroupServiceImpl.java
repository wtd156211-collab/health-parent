package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.common.entity.PageResult;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.mapper.CheckGroupMapper;
import com.itheima.pojo.CheckGroup;
import com.itheima.service.CheckGroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CheckGroupServiceImpl implements CheckGroupService {

    @Autowired
    private CheckGroupMapper checkGroupMapper;

    @Override
    public PageResult findPage(QueryPageBean queryPageBean) {
        log.info("分页查询检查组：{}", queryPageBean);
        PageHelper.startPage(queryPageBean.getCurrentPage(), queryPageBean.getPageSize());
        Page<CheckGroup> page = checkGroupMapper.findPage(queryPageBean);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void add(CheckGroup checkGroup, Integer[] checkitemIds) {
        log.info("新增检查组：{}, 检查项ID：{}", checkGroup, checkitemIds);
        // 1. 新增检查组
        checkGroupMapper.add(checkGroup);
        // 2. 新增检查组与检查项的关联关系
        Integer checkGroupId = checkGroup.getId();
        if (checkitemIds != null && checkitemIds.length > 0) {
            checkGroupMapper.addCheckGroupCheckItem(checkGroupId, checkitemIds);
        }
        log.info("新增检查组成功");
    }
    @Override
     public CheckGroup findById(Integer id) {
        log.info("根据id查询检查组，id = {}", id);
        if (id == null || id <= 0) {
            log.warn("无效的id参数：{}", id);
            return null;
        }
        CheckGroup checkGroup = checkGroupMapper.findById(id);
        log.info("查询结果：{}", checkGroup);
        return checkGroup;
    }
    @Override
     public Integer[] findCheckItemIdsByCheckGroupId(Integer id) {
        log.info("根据检查组ID查询已关联的检查项ID，检查组ID = {}", id);
        if (id == null || id <= 0) {
            log.warn("无效的检查组ID参数：{}", id);
            return null;
        }
        Integer[] checkItemIds = checkGroupMapper.findCheckItemIdsByCheckGroupId(id);
        log.info("查询结果：{}", checkItemIds);
        return checkItemIds;
    }

    @Override
    public void edit(CheckGroup checkGroup, Integer[] checkitemIds) {
        log.info("编辑检查组：{}, 检查项ID：{}", checkGroup, checkitemIds);
        checkGroupMapper.edit(checkGroup);
        checkGroupMapper.deleteCheckGroupCheckItemByCheckGroupId(checkGroup.getId());
        if (checkitemIds != null && checkitemIds.length > 0) {
            checkGroupMapper.addCheckGroupCheckItem(checkGroup.getId(), checkitemIds);
        }
    }

    @Override
    public void deleteById(Integer id) {
        log.info("删除检查组ID为{}", id);
        checkGroupMapper.deleteCheckGroupCheckItemByCheckGroupId(id);
        checkGroupMapper.delete(id);
        log.info("删除检查组成功");
    }
}

