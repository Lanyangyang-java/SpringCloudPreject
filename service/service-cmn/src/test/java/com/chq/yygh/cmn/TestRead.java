package com.chq.yygh.cmn;

import com.alibaba.excel.EasyExcel;

/**
 * @title TestRead
 * @Author: 常豪强
 * @create 2024/9/24 19:23
 **/
public class TestRead {
    public static void main(String[] args) {
        //路径
        String fileName = "C:\\Users\\asus\\Desktop\\excel\\test1727173571784.xlsx";

        //调用方法
        EasyExcel.read(fileName,UserData.class,new UserDataListener()).sheet().doRead();

    }
}
