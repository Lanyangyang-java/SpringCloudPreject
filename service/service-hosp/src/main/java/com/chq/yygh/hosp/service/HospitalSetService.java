package com.chq.yygh.hosp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.chq.yygh.model.hosp.HospitalSet;
import org.springframework.stereotype.Service;

/**
 * @Author: 常豪强
 **/
public interface HospitalSetService extends IService<HospitalSet> {
    //根据传递过来医院编码，查询数据库，查询签名 获取签名key
    String getSignKey(String hoscode);
}
