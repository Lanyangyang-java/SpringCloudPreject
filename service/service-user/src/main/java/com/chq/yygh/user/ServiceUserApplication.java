package com.chq.yygh.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * @title ServiceUserApplication
 * @Author: 常豪强
 * @create 2024/9/28 19:30
 **/

@SpringBootApplication
@ComponentScan(basePackages = "com.chq")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.chq")
public class ServiceUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServiceUserApplication.class, args);
    }
}