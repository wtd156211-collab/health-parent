package com.itheima.controller;

import com.itheima.common.entity.PageResult;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.common.entity.Result;
import com.itheima.pojo.CheckGroup;
import com.itheima.service.CheckGroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/checkGroup")
public class CheckGroupController {


    @Autowired
    private CheckGroupService checkGroupService;

    /**
     * 分页查询检查组
     */
    @GetMapping("/findPage")
    public PageResult findPage(QueryPageBean queryPageBean){
        log.info("分页查询检查组：{}", queryPageBean);
        PageResult page = checkGroupService.findPage(queryPageBean);
        return page;
    }

    /**
     * 新增检查组
     */
    @PostMapping("/add")
    public Result add(@RequestBody CheckGroup checkGroup, @RequestParam("checkitemIds") Integer[] checkitemIds){
        log.info("新增检查组：{}", checkGroup);
        checkGroupService.add(checkGroup, checkitemIds);
        return new Result(true, "新增成功");
    }

    /**
     * 根据检查组ID查询检查组详情
     */
    @GetMapping("/findById")
    public Result findById(@RequestParam(name = "id", required = true) Integer id) {
        log.info("查询检查组ID为{}的详情", id);
        CheckGroup checkGroup = checkGroupService.findById(id);
        return new Result(true, "查询成功", checkGroup);
    }
    /**
     * 根据检查组id查询已关联的检查项id
     */
    @GetMapping("/findCheckItemIdsByCheckGroupId")
    public Result findCheckItemIdsByCheckGroupId(@RequestParam("checkgroupId") Integer checkgroupId) {
        log.info("查询检查组ID为{}的已关联的检查项id", checkgroupId);
        Integer[] checkItemIds = checkGroupService.findCheckItemIdsByCheckGroupId(checkgroupId);
        return new Result(true, "查询成功", checkItemIds);
    }
    /**
     * 编辑检查组
     */
    @PutMapping("/edit")
    public Result edit(@RequestBody CheckGroup checkGroup, @RequestParam("checkitemIds") Integer[] checkitemIds) {
        log.info("编辑检查组：{}", checkGroup);
        checkGroupService.edit(checkGroup, checkitemIds);
        return new Result(true, "编辑成功");
    }

    /**
     * 删除检查组
     */
    @DeleteMapping("/deleteById")
    public Result deleteById(@RequestParam("id") Integer id) {
        log.info("删除检查组ID为{}", id);
        checkGroupService.deleteById(id);
        return new Result(true, "删除成功");
    }
}

