package com.chq.yygh.hosp.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.chq.yygh.common.result.Result;
import com.chq.yygh.common.utils.MD5;
import com.chq.yygh.model.hosp.HospitalSet;
import com.chq.yygh.hosp.service.HospitalSetService;
import com.chq.yygh.vo.hosp.HospitalSetQueryVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

/**
 * @Author: 常豪强
 **/
@RestController
@RequestMapping("/admin/hosp/hospitalSet")
//@CrossOrigin //解决跨域问题
public class HospitalSetController {

    //注入Service
    @Autowired
    private HospitalSetService hospitalSetService;

    /**
     * 1.查询医院设置表所有信息
     */
    @ApiOperation(value = "获取所有医院设置")
    @GetMapping("findAll")
    public Result findAll(){
        List<HospitalSet> list = hospitalSetService.list();
        return Result.ok(list);
    }

    /**
     * 2.逻辑删除医院设置
     */
    @ApiOperation(value = "逻辑医院设置")
    @DeleteMapping("{id}")
    public Result removeHospSet(@PathVariable Long id){
        boolean flag = hospitalSetService.removeById(id);
        if (flag){
            return Result.ok();
        }else {
            return Result.fail();
        }
    }

    /**
    * 3.条件查询带分页
    * @param current 当前页面
    * @param size 每页显示条数
    * @param hospitalSetQueryVo 当前页面
    * 思路: 创建vo类 封装条件 编写controller 获取对象条件 分页数据
    * */
    //@RequestBody(required = false) 已json的形式传递数据 false 可以为空 可以为前端提高方便
    @PostMapping("/findPageHospSet/{current}/{size}")
    public Result findPageHospSet(@PathVariable long current,
                                  @PathVariable long size,
                                  @RequestBody(required = false) HospitalSetQueryVo hospitalSetQueryVo
                                  ){
        //1.创建Page对象 传递 current size
        Page<HospitalSet> page = new Page<>(current,size);

        //2构建条件
        QueryWrapper<HospitalSet> wrapper = new QueryWrapper<>();
        String hosname = hospitalSetQueryVo.getHosname();
        String hoscode = hospitalSetQueryVo.getHoscode();
        //不等于空 执行if
        if(!StringUtils.isEmpty(hosname)){
            //执行模糊查询
            wrapper.like("hosname",hospitalSetQueryVo.getHosname());
        }

        if(!StringUtils.isEmpty(hoscode)){
            //执行查询
            wrapper.eq("hoscode",hospitalSetQueryVo.getHoscode());
        }

        //调用方法 实现分页查询
        Page<HospitalSet> hospitalSetPage = hospitalSetService.page(page, wrapper);

        //返回结果
        return Result.ok(hospitalSetPage);
    }

    /**
     * 4.添加医院设置
     */
    @PostMapping("saveHospitalSet")
    public Result saveHospitalSet(@RequestBody HospitalSet hospitalSet){
        //设置 状态 0 不使用 1 使用
        hospitalSet.setStatus(1);
        //签名密钥
        Random random = new Random();
        hospitalSet.setSignKey(MD5.encrypt(System.currentTimeMillis()+""+random.nextInt(1000)));

        //调用service
        boolean save = hospitalSetService.save(hospitalSet);
        if (save){
            return Result.ok();
        }else {
            return Result.fail();
        }
    }

    /**
     * 5.根据id查询获取医院设置
     */
    @GetMapping("getHospSet/{id}")
    public Result getHospSet(@PathVariable Long id){

        HospitalSet hospitalSet = hospitalSetService.getById(id);
        return Result.ok(hospitalSet);
    }

    /**
     * 6.修改医院设置
     * 修改 根据 id 回显数据
     */
    @PostMapping("updateHospitalSet")
    public Result updateHospitalSet(@RequestBody HospitalSet hospitalSet){

        boolean flag = hospitalSetService.updateById(hospitalSet);

        if (flag){
            return Result.ok();
        }else {
            return Result.fail();
        }
    }

    /**
     * 7.批量删除
     * 也是逻辑删除
     */
    @DeleteMapping("batchRemove")
    public Result batchRemove(@RequestBody List<Long> idList){
        boolean flag = hospitalSetService.removeByIds(idList);
        if (flag){
            return Result.ok();
        }else {
            return Result.fail();
        }
    }

    /**
     * 8.锁定 解锁
     */
    @PutMapping("lockHospitalSet/{id}/{status}")
    public Result lockHospitalSet(@PathVariable Long id,
                                  @PathVariable Integer status){
        //根据id查询医院设置信息
        HospitalSet hospitalSet = hospitalSetService.getById(id);
        //设置状态
        hospitalSet.setStatus(status);
        //调用service
        hospitalSetService.updateById(hospitalSet);
        return Result.ok();
    }
    /**
     * 9.发送签名密钥
     */
    @PutMapping("sendKey/{id}")
    public Result sendKey(@PathVariable Long id){
        HospitalSet hospitalSet = hospitalSetService.getById(id);
        String signKey = hospitalSet.getSignKey();
        String hoscode = hospitalSet.getHoscode();
        //TODO 发送短信到手机
        return Result.ok();
    }





}
