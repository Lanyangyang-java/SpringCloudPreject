package com.chq.yygh.cmn.controller;

/**
 * @title DictController
 * @Author: 常豪强
 * @create 2024/9/24 15:21
 **/

import com.chq.yygh.cmn.service.DictService;
import com.chq.yygh.common.result.Result;
import com.chq.yygh.model.cmn.Dict;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Api(value = "数据字典接口")
@RestController
@RequestMapping("/admin/cmn/dict")
//@CrossOrigin //跨域
public class DictController {

    @Autowired
    private DictService dictService;

    /**
     * 根据id查询子数据列表
     */
    @ApiOperation(value = "根据数据id查询子数据列表")
    @GetMapping("/findChildData/{id}")
    public Result findChildData(@PathVariable Long id){
      List<Dict> list = dictService.findChildData(id);
        return Result.ok(list);
    }

    /**
     * 导出数据字典
     * @param response
     * @return
     */
    @ApiOperation(value = "数据字典导出")
    @GetMapping("/exportData")
    public Result exportData(HttpServletResponse response){
        dictService.exportData(response);
        return Result.ok();
    }

    /**
     * 数据字典导入
     * @param file
     * @return
     */
    @ApiOperation(value = "数据字典导入")
    @PostMapping("/importData")
    public Result importData(MultipartFile file){
        dictService.importData(file);
        return Result.ok();
    }


    /**
     * 根据 dictcode和value查询
     * 获取数据字典名称
     */

    //根据 dictcode和value查询
    @ApiOperation(value = "获取数据字典名称")
    @GetMapping(value = "/getName/{dictCode}/{value}")
    public String getName(
            @PathVariable("dictCode") String dictCode,
            @PathVariable("value") String value) {
        return dictService.getDictName(dictCode, value);
    }

    //根据value查询
    @ApiOperation(value = "获取数据字典名称")
    @GetMapping(value = "/getName/{value}")
    public String getName(@PathVariable("value") String value) {
        return dictService.getDictName("", value);
    }


    @ApiOperation(value = "根据dictCode获取下级节点")
    @GetMapping(value = "/findByDictCode/{dictCode}")
    public Result findByDictCode(@PathVariable String dictCode) {
        List<Dict> list = dictService.findByDictCode(dictCode);
        return Result.ok(list);
    }
}
