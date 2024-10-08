package com.chq.yygh.cmn.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.chq.yygh.cmn.mapper.DictMapper;
import com.chq.yygh.model.cmn.Dict;
import com.chq.yygh.vo.cmn.DictEeVo;
import org.springframework.beans.BeanUtils;

/**
 * @title DictListener
 * @Author: 常豪强
 * @create 2024/9/24 20:03
 **/
public class DictListener extends AnalysisEventListener<DictEeVo> {

    private DictMapper dictMapper;

    public DictListener(DictMapper dictMapper) {
        this.dictMapper = dictMapper;
    }

    @Override
    public void invoke(DictEeVo data, AnalysisContext context) {
        //调用方法 添加数据库
        Dict dict = new Dict();
        BeanUtils.copyProperties(data,dict);
        dictMapper.insert(dict);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }
}
