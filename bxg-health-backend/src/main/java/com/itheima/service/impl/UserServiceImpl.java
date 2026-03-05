package com.itheima.service.impl;

import com.itheima.common.utils.JwtUtils;
import com.itheima.mapper.UserMapper;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.User;
import com.itheima.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public LoginInfo login(LoginInfo loginInfo) {
        LoginInfo info = userMapper.selectByUsernameAndPassword(loginInfo);
        if (info != null) {
            // 生成 JWT token
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", info.getId());
            claims.put("username", info.getUsername());

            String token = JwtUtils.generateToken(claims);

            log.info("用户登录成功，生成token：{}", token);
            return new LoginInfo(info.getId(), info.getUsername(), null, token);
        }
        return null;
    }
}
