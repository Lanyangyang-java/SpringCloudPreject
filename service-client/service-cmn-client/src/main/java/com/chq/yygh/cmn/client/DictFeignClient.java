package com.chq.yygh.cmn.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @title DictFeignClient
 * @Author: 常豪强
 * @create 2024/9/27 8:14
 **/

@FeignClient("service-cmn")
@Repository
public interface DictFeignClient {

    //根据dictcode和value查询
    @GetMapping(value = "/admin/cmn/dict/getName/{dictCode}/{value}")
    public String getName(@PathVariable("dictCode") String dictCode,
                          @PathVariable("value") String value);
    //根据value查询
    @GetMapping(value = "/admin/cmn/dict/getName/{value}")
    public String getName(@PathVariable("value") String value);
}
