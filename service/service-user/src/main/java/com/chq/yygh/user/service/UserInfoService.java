package com.chq.yygh.user.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.chq.yygh.model.user.UserInfo;
import com.chq.yygh.vo.user.LoginVo;
import com.chq.yygh.vo.user.UserAuthVo;
import com.chq.yygh.vo.user.UserInfoQueryVo;

import java.util.Map;

/**
 * @title HospitalController
 * @Author: 常豪强
 * @create 2024/9/26 19:34
 **/
public interface UserInfoService extends IService<UserInfo> {
    //手机号登录
    Map<String, Object> loginUser(LoginVo loginVo);

    //根据openid获取用户信息
    UserInfo selectWxInfoOpenId(String openid);

    //用户认证
    void userAuth(Long userId, UserAuthVo userAuthVo);

    //用户列表（条件查询带分页）
    IPage<UserInfo> selectPage(Page<UserInfo> pageParam, UserInfoQueryVo userInfoQueryVo);

    //用户锁定
    void lock(Long userId, Integer status);

    //用户详情
    Map<String, Object> show(Long userId);

    //认证审批
    void approval(Long userId, Integer authStatus);
}
