package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.common.entity.QueryPageBean;
import com.itheima.pojo.CheckItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CheckItemMapper {

    /**
     * 查询总记录数
     */
    @Select("select count(*) from t_checkitem")
    public Long count();

    /**
     * 分页查询
     */
    @Select("select * from t_checkitem limit #{start},#{size}")
    public List<CheckItem> findByPage(Integer start, Integer size);

    /**
     * 分页查询检查项
     */
    @Select("<script>" +
            "select * from t_checkitem" +
            "<where>" +
            "<if test='queryString != null and queryString != \"\"'>" +
            " and name like concat('%', #{queryString}, '%')" +
            "</if>" +
            "</where>" +
            "</script>")
    Page<CheckItem> findPage(QueryPageBean queryPageBean);

    /**
     * 新增检查项
     */
    @Insert("insert into t_checkitem(code, name, sex, age, price, type, remark, attention) " +
            "values(#{code}, #{name}, #{sex}, #{age}, #{price}, #{type}, #{remark}, #{attention})")
    void add(CheckItem checkItem);

    /**
     * 根据id查询检查项
     */
    @Select("select id, code, name, sex, age, price, type, remark, attention from t_checkitem where id = #{id}")
    CheckItem findById(Integer id);

    /**
     * 编辑检查项
     */
    @Update("UPDATE t_checkitem " +
            "SET code = #{code}, " +
            "name = #{name}, " +
            "sex = #{sex}, " +
            "age = #{age}, " +
            "price = #{price}, " +
            "type = #{type}, " +
            "remark = #{remark}, " +
            "attention = #{attention} " +
            "WHERE id = #{id}")
    void edit(CheckItem checkItem);

    /**
     * 删除检查项
     */
    @Delete("delete from t_checkitem where id = #{id}")
    void delete(Integer id);

    /**
     * 查询所有检查项
     */
    @Select("select id, code, name, sex, age, price, type, remark, attention from t_checkitem")
    List<CheckItem> findAll();
}
