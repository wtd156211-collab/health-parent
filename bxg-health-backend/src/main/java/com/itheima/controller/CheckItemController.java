package com.itheima.controller;

import com.github.pagehelper.Page;
import com.itheima.common.constant.MessageConstant;
import com.itheima.common.entity.PageResult;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.common.entity.Result;
import com.itheima.pojo.CheckItem;
import com.itheima.service.CheckItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkItem")
@Slf4j
public class CheckItemController {

    @Autowired
    private CheckItemService checkItemService;

    @GetMapping("/findPage")
    public PageResult findPage(QueryPageBean queryPageBean) {
        log.info("分页查询检查项：{}", queryPageBean);

        Page<CheckItem> page = checkItemService.findPage(queryPageBean);

        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 新增检查项
     */
    @PostMapping("/add")
    public Result add(@RequestBody CheckItem checkItem) {
        log.info("新增检查项：{}", checkItem);
        checkItemService.add(checkItem);
        return new Result(true, MessageConstant.ADD_CHECKITEM_SUCCESS);
    }

    /**
     * 根据检查项ID查询检查项详情
     */
    @GetMapping("/findById")
    public Result findById(@RequestParam(name = "id", required = true) Integer id) {
        log.info("查询检查项ID为{}的详情", id);
        CheckItem checkItem = checkItemService.findById(id);
        return new Result(true, MessageConstant.QUERY_CHECKITEM_SUCCESS, checkItem);
    }

    /**
     * 编辑检查项
     */
     @PutMapping("/edit")
    public Result edit(@RequestBody CheckItem checkItem) {
        log.info("编辑检查项：{}", checkItem);
        checkItemService.edit(checkItem);
        return new Result(true, MessageConstant.EDIT_CHECKITEM_SUCCESS);
    }

    /**
     * 删除检查项
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam(name = "id", required = true) Integer id) {
        log.info("删除检查项ID为{}", id);
        checkItemService.delete(id);
        return new Result(true, MessageConstant.DELETE_CHECKITEM_SUCCESS);
    }

    /**
     * 查询所有检查项
     */
    @GetMapping("/findAll")
    public Result findAll() {
        log.info("查询所有检查项");
        List<CheckItem> checkItemList = checkItemService.findAll();
        return new Result(true, MessageConstant.QUERY_CHECKITEM_SUCCESS, checkItemList);
    }
}
