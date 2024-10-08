package com.chq.yygh.hosp.service;


import com.chq.yygh.model.hosp.Hospital;
import com.chq.yygh.vo.hosp.HospitalQueryVo;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

/**
 * @title HospitalService
 * @Author: 常豪强
 * @create 2024/9/25 17:04
 **/
public interface HospitalService {


    /**
     * 上传医院信息
     *
     * @param paramMap
     */
    void save(Map<String, Object> paramMap);

    /**
     * 查询医院
     *
     * @param hoscode
     * @return
     */
    Hospital getByHoscode(String hoscode);

    /**
     * 医院列表
     * @param page
     * @param limit
     * @param hospitalQueryVo
     * @return
     */
    Page<Hospital> selectPage(Integer page, Integer limit, HospitalQueryVo hospitalQueryVo);

    /**
     * 更新医院上线状态
     * @param id
     * @param status
     */
    void updateStatus(String id, Integer status);

    /**
     * 获取医院详情
     * @param id
     * @return
     */
    Map<String, Object> getHospById(String id);

    /**
     * 获取医院名称
     * @param hoscode
     * @return
     */
    String getHospName(String hoscode);

    /**
     * 根据医院名称查询
     * @param hosname
     * @return
     */
    List<Hospital> findByHosname(String hosname);

    /**
     * 医院预约挂号详情
     * @param hoscode
     * @return
     */
    Map<String, Object> item(String hoscode);
}
