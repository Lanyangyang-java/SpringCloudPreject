package com.chq.yygh.cmn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.chq.yygh.model.cmn.Dict;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @title DictService
 * @Author: 常豪强
 * @create 2024/9/24 15:19
 **/
public interface DictService extends IService<Dict> {

    //根据数据id查询子数据列表
    List<Dict> findChildData(Long id);

    //导出
    void exportData(HttpServletResponse response);

    //导出
    void importData(MultipartFile file);

    //根据 dictcode和value查询
    String getDictName(String dictCode, String value);

    //根据dictCode获取下级节点
    List<Dict> findByDictCode(String dictCode);
}
