package com.chq.yygh.cmn;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @title UserDataListener
 * @Author: 常豪强
 * @create 2024/9/24 18:32
 **/
public class UserDataListener extends AnalysisEventListener<UserData> {

    //一行一行的读
    @Override
    public void invoke(UserData data, AnalysisContext analysisContext) {
        System.out.println(data);
    }

    //读标头方法
    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        System.out.println("表头:" + headMap);
    }

    //读之后执行
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        System.out.println(context);
    }
}
