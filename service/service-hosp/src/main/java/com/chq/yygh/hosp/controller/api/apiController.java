package com.chq.yygh.hosp.controller.api;

import com.chq.yygh.common.exception.YyghException;
import com.chq.yygh.common.helper.HttpRequestHelper;
import com.chq.yygh.common.result.Result;
import com.chq.yygh.common.result.ResultCodeEnum;
import com.chq.yygh.common.utils.MD5;
import com.chq.yygh.hosp.service.DepartmentService;
import com.chq.yygh.hosp.service.HospitalService;
import com.chq.yygh.hosp.service.HospitalSetService;
import com.chq.yygh.hosp.service.ScheduleService;
import com.chq.yygh.model.hosp.Department;
import com.chq.yygh.model.hosp.Hospital;
import com.chq.yygh.model.hosp.Schedule;
import com.chq.yygh.vo.hosp.DepartmentQueryVo;
import com.chq.yygh.vo.hosp.ScheduleQueryVo;
import com.sun.xml.internal.bind.v2.TODO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * @title apiController
 * @Author: 常豪强
 * @create 2024/9/25 17:06
 **/
@Api(tags = "医院管理API接口")
@RestController
@RequestMapping("/api/hosp")
public class apiController {

    @Autowired
    private HospitalService hospitalService;

    @Autowired
    private HospitalSetService hospitalSetService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private ScheduleService scheduleService;

    //saveHospital
    @ApiOperation(value = "上传医院")
    @PostMapping("saveHospital")
    public Result saveHospital(HttpServletRequest request) {
        //获取传递过来的医院信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());
        //1。获取医院系统传递过来的签名 进行MD5加密
        String hospSign = (String) paramMap.get("sign");
        //2.根据传递过来的医院编码 查询数据库 查询签名 获取签名key
        String hoscode = (String) paramMap.get("hoscode");
        String signKey = hospitalSetService.getSignKey(hoscode);
        //3 把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);
        //4 判断签名是否一致
        if (!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }
        //传输过程中“+”转换为了“ ”，因此我们要转换回来
        String logoDataString = (String) paramMap.get("logoData");
        System.out.println(logoDataString);
        if (!StringUtils.isEmpty(logoDataString)) {
            String logoData = logoDataString.replaceAll(" ", "+");
            System.out.println(logoData);
            paramMap.put("logoData", logoData);
        }

        //调用service方法
        hospitalService.save(paramMap);
        return Result.ok();

    }

    @ApiOperation(value = "获取医院信息")
    @PostMapping("hospital/show")
    public Result getHospital(HttpServletRequest request) {
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());

        //获取医院编码
        String hoscode = (String) paramMap.get("hoscode");
        //1。获取医院系统传递过来的签名 进行MD5加密
        String hospSign = (String) paramMap.get("sign");
        //2.根据传递过来的医院编码 查询数据库 查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);
        //3 把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);
        //4 判断签名是否一致
        if (!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }
        //调用service方法实现根据医院编号查询
        Hospital hospital = hospitalService.getByHoscode(hoscode);
        return Result.ok(hospital);

    }

    @ApiOperation(value = "上传科室")
    @PostMapping("saveDepartment")
    public Result saveDepartment(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());


        //获取医院编码
        String hoscode = (String) paramMap.get("hoscode");

        //获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }

        //调用service方法
        departmentService.save(paramMap);
        return Result.ok();
    }


    @ApiOperation(value = "查询科室")
    @PostMapping("department/list")
    public Result findDepartment(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());


        //获取医院编码
        String hoscode = (String) paramMap.get("hoscode");

        //分页 当前页 page 每页记录数 limit
        int page = StringUtils.isEmpty(paramMap.get("page"))?1:Integer.parseInt((String) paramMap.get("page"));
        int limit = StringUtils.isEmpty(paramMap.get("limit"))?1:Integer.parseInt((String) paramMap.get("limit"));
        //TODO 标签效验
        //获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }
        DepartmentQueryVo departmentQueryVo = new DepartmentQueryVo();
        departmentQueryVo.setHoscode(hoscode);


        //调用service方法
        Page<Department> pageMode1 = departmentService.findPageDepartment(page, limit, departmentQueryVo);

        return Result.ok(pageMode1);
    }

    @ApiOperation(value = "删除科室")
    @PostMapping("department/remove")
    public Result department(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());


        //获取医院编码，科室编号
        String hoscode = (String) paramMap.get("hoscode");
        String depcode = (String) paramMap.get("depcode");

        //TODO 标签效验
        //获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }

        //调用service方法
        departmentService.remove(hoscode, depcode);
        return Result.ok();
    }

    @ApiOperation(value = "上传排班")
    @PostMapping("saveSchedule")
    public Result saveSchedule(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());

        //获取医院编码，科室编号
        String hoscode = (String) paramMap.get("hoscode");

        //TODO 标签效验
        //获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }

        //调用service方法
        scheduleService.save(paramMap);
        return Result.ok();
    }

    @ApiOperation(value = "查询排班")
    @PostMapping("schedule/list")
    public Result schedule(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(request.getParameterMap());

        //获取医院编码
        String hoscode = (String) paramMap.get("hoscode");

        //分页 当前页 page 每页记录数 limit
        int page = StringUtils.isEmpty(paramMap.get("page"))?1:Integer.parseInt((String) paramMap.get("page"));
        int limit = StringUtils.isEmpty(paramMap.get("limit"))?1:Integer.parseInt((String) paramMap.get("limit"));
        //TODO 标签效验
        //获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }

        //调用scheduleService
        ScheduleQueryVo scheduleQueryVo = new ScheduleQueryVo();
        scheduleQueryVo.setHoscode(hoscode);
        Page<Schedule> schedules = scheduleService.selectPage(page, limit, scheduleQueryVo);
        return Result.ok(schedules);
    }


    @ApiOperation(value = "删除排班")
    @PostMapping("schedule/remove")
    public Result removeSchedule(HttpServletRequest request) {
        //获取传递过来的科室信息
        Map<String, String[]> requestMap = request.getParameterMap();
        Map<String, Object> paramMap = HttpRequestHelper.switchMap(requestMap);

        //获取医院编号
        String hoscode = (String) paramMap.get("hoscode");
        //获取排版编号
        String hosScheduleId = (String) paramMap.get("hosScheduleId");

        System.out.println("hosScheduleId = " + hosScheduleId);
        //TODO 签名校验
        //1 获取医院系统传递过来的签名，签名进行MD5加密
        String hospSign = (String) paramMap.get("sign");

        //2 根据传递过来医院编码，查询数据库，查询签名 获取签名key
        String signKey = hospitalSetService.getSignKey(hoscode);

        //3 把数据库查出来的签名进行MD5加密
        String signKeyMD5 = MD5.encrypt(signKey);

        //4 判断签名是否一致
        if(!hospSign.equals(signKeyMD5)) {
            throw new YyghException(ResultCodeEnum.SIGN_ERROR);
        }
        scheduleService.remove(hoscode, hosScheduleId);
        return Result.ok();
    }
}
