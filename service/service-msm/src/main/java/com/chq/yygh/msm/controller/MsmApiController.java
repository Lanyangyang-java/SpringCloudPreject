package com.chq.yygh.msm.controller;

import com.chq.yygh.common.result.Result;
import com.chq.yygh.msm.service.MsmService;
import com.chq.yygh.msm.utils.RandomUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

/**
 * @title MsmApiController
 * @Author: 常豪强
 * @create 2024/9/29 10:20
 **/
@RestController
@RequestMapping("/api/msm")
public class MsmApiController {

    @Autowired
    private MsmService msmService;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    //发送手机短信
    @GetMapping("/send/{phone}")
    public Result sendCode(@PathVariable String phone) {
        //从redis获取验证码 如果获取到 返回ok
        //key 手机号, value 验证码
        String code = redisTemplate.opsForValue().get(phone);
        if (!StringUtils.isEmpty(code)) {
            //code 不为空 返回ok
            return Result.ok();
        }
        //如果redis获取不到
        //生成验证码 通过短信服务进行发送

        code = RandomUtil.getSixBitRandom();
        //调用service方法 短信服务发送
        boolean isSend = msmService.send(phone, code);
        //生成验证码放到redis中 设置有效时间
        if (isSend) {
            redisTemplate.opsForValue().set(phone, code, 2, TimeUnit.MINUTES);
            return Result.ok();
        }else {
            return Result.fail().message("发送短信失败");
        }


    }


}
