package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.pojo.CheckGroup;
import com.itheima.pojo.CheckItem;
import lombok.Data;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CheckGroupMapper {

    /**
     * 分页查询检查组（支持条件查询）
     */
    @Select("<script>" +
            "select * from t_checkgroup" +
            "<where>" +
            "<if test='queryString != null and queryString != \"\"'>" +
            " and code like concat('%', #{queryString}, '%') " +
            " or name like concat('%', #{queryString}, '%') " +
            " or helpCode like concat('%', #{queryString}, '%')" +
            "</if>" +
            "</where>" +
            "</script>")
    Page<CheckGroup> findPage(QueryPageBean queryPageBean);

    /**
     * 新增检查组
     */
    void add(CheckGroup checkGroup);

    /**
     * 新增检查组与检查项的关联关系
     */
    void addCheckGroupCheckItem(@Param("checkgroupId") Integer checkgroupId, @Param("checkitemIds") Integer[] checkitemIds);

    /**
     * 根据检查组ID查询检查组详情
     */
    @Select("select * from t_checkgroup where id = #{id}")
    CheckGroup findById(Integer id);

    /**
     * 根据检查组ID查询检查项ID集合
     */
    @Select("select checkitem_id from t_checkgroup_checkitem where checkgroup_id = #{id}")
    Integer[] findCheckItemIdsByCheckGroupId(Integer id);

    /**
     * 编辑检查组
     */
    @Update("update t_checkgroup set code=#{code}, name=#{name}, helpCode=#{helpCode}, " +
            "sex=#{sex}, remark=#{remark} where id=#{id}")
    void edit(CheckGroup checkGroup);

    /**
     * 根据检查组ID删除检查组与检查项的关联关系
     */
    @Delete("delete from t_checkgroup_checkitem where checkgroup_id = #{id}")
    void deleteCheckGroupCheckItemByCheckGroupId(Integer id);

    /**
     * 删除检查组
     */
    @Delete("delete from t_checkgroup where id = #{id}")
    void delete(Integer id);
}
