package com.chq.yygh.hosp.repository;

import com.chq.yygh.model.hosp.Department;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * @title DepartmentRepository
 * @Author: 常豪强
 * @create 2024/9/25 21:25
 **/
@Repository
public interface DepartmentRepository extends MongoRepository<Department,String> {

    /**
     * 上传科室信息
     * @param hoscode
     * @param depcode
     * @return
     */
    Department getDepartmentByHoscodeAndDepcode(String hoscode, String depcode);
}
