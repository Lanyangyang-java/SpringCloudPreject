package com.chq.yygh.user.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * @title HospitalController
 * @Author: 常豪强
 * @create 2024/9/26 19:34
 **/

@Configuration
@MapperScan("com.chq.yygh.user.mapper")
public class UserConfig {
}
