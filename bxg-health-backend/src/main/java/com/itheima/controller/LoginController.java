package com.itheima.controller;

import com.itheima.common.constant.MessageConstant;
import com.itheima.common.entity.Result;
import com.itheima.pojo.LoginInfo;
import com.itheima.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录控制器
 */
@Slf4j
@RestController
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginInfo loginInfo) {
        log.info("用户登录：{}", loginInfo);
        LoginInfo info= userService.login(loginInfo);
        if (info == null){
            return new Result(false, MessageConstant.LOGIN_FAILED);
        }
        return new Result(true, MessageConstant.LOGIN_SUCCESS,info.getToken());
    }

}
