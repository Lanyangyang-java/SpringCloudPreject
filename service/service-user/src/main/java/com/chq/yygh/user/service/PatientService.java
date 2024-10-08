package com.chq.yygh.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.chq.yygh.model.user.Patient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @title PatientService
 * @Author: 常豪强
 * @create 2024/10/2 23:14
 **/

public interface PatientService extends IService<Patient> {

    //获取就诊人列表
    List<Patient> findAllUserId(Long userId);

    //根据id获取就诊人信息
    Patient getPatientId(Long id);

}