package com.chq.yygh.msm.service;

/**
 * @title MsmService
 * @Author: 常豪强
 * @create 2024/9/29 9:49
 **/
public interface MsmService {
    //发送手机验证码
    boolean send(String phone, String code);
}
