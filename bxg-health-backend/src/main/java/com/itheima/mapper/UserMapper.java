package com.itheima.mapper;

import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    User login(User user);

    @Select("select id,username,password from t_user where username=#{username} and password=#{password}")
    LoginInfo selectByUsernameAndPassword(LoginInfo loginInfo);
}
