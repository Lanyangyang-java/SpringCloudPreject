package com.chq.yygh.cmn;

import com.alibaba.excel.EasyExcel;

import java.util.ArrayList;

/**
 * @title TestWrite
 * @Author: 常豪强
 * @create 2024/9/24 18:07
 **/
public class TestWrite {

    public static void main(String[] args) {
        //创建list集合
        ArrayList<UserData> list = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            UserData data = new UserData();
            //id就是集合的下标
            data.setUid(i);
            data.setUsername("常豪强="+i+"号");
            list.add(data);
        }
        //集合里有20条数据
        String fileName = "C:\\Users\\asus\\Desktop\\excel\\test"+System.currentTimeMillis()+".xlsx";

        EasyExcel.write(fileName,UserData.class).sheet("用户信息").doWrite(list);

    }

}
