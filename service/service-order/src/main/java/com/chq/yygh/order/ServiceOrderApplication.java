package com.chq.yygh.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * @title ServiceOrderApplication
 * @Author: 常豪强
 * @create 2024/10/8 20:53
 **/
@SpringBootApplication
@ComponentScan(basePackages = {"com.chq"})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.chq"})
public class ServiceOrderApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServiceOrderApplication.class, args);
    }
}