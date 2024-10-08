package com.chq.yygh.hosp.repository;

import com.chq.yygh.model.hosp.Schedule;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Date;
import java.util.List;

/**
 * @title ScheduleRepository
 * @Author: 常豪强
 * @create 2024/9/26 11:07
 **/
public interface ScheduleRepository extends MongoRepository<Schedule,String> {
    // 上传排班信息
    Schedule getScheduleByHoscodeAndHosScheduleId(String hoscode, String hosScheduleId);

    //根据医院编号 和 科室编号 ，查询排班规则数据
    List<Schedule> findScheduleByHoscodeAndDepcodeAndWorkDate(String hoscode, String depcode, Date toDate);
}
