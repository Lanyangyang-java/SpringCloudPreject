package com.chq.yygh.cmn.service.Impl;

import com.alibaba.excel.EasyExcel;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.chq.yygh.cmn.listener.DictListener;
import com.chq.yygh.cmn.mapper.DictMapper;
import com.chq.yygh.cmn.service.DictService;
import com.chq.yygh.model.cmn.Dict;
import com.chq.yygh.vo.cmn.DictEeVo;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/**
 * @title DictServiceImpl
 * @Author: 常豪强
 * @create 2024/9/24 15:19
 **/
@Service
public class DictServiceImpl extends ServiceImpl<DictMapper, Dict> implements DictService {


    /**
     * 根据数据id 查询子数据列表
     *
     * @param id
     * @return
     */
    @Override
    @Cacheable(value = "dict",keyGenerator = "keyGenerator")
    public List<Dict> findChildData(Long id) {
        QueryWrapper<Dict> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id", id);
        List<Dict> dictList = baseMapper.selectList(wrapper);
        //向list集合每个 dict 对象 中 设置 hasChildren
        dictList.forEach(dict -> {
            boolean isChild = this.isChildren(dict.getId());
            dict.setHasChildren(isChild);
        });
        return dictList;
    }

    /**
     * 导出数据字典
     *
     * @param response
     */
    @Override
    public void exportData(HttpServletResponse response) {
        try {
            //设置下载信息
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            //这里的UrlEncoding.code可以防止中文乱码  当然和EasyExcel没有关系
            String fileName = URLEncoder.encode("数据字典", "UTF-8");
            response.setHeader("Content-disposition", "attachment:filename=" + fileName + ".xlsx");

            //查询数据库
            List<Dict> dictList = baseMapper.selectList(null);
            //创建list集合
            List<DictEeVo> dictEeVoList = new ArrayList<>();
            for (Dict dict : dictList) {
                DictEeVo dictEeVo = new DictEeVo();
                //复制操作
                BeanUtils.copyProperties(dict, dictEeVo);
                dictEeVoList.add(dictEeVo);
            }
            //调用方法 写操作
            EasyExcel.write(response.getOutputStream(), DictEeVo.class).sheet("数据字典").doWrite(dictEeVoList);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 导入数据字典
     *
     * @param file
     */
    @Override
    @CacheEvict(value = "dict", allEntries=true)
    public void importData(MultipartFile file) {
        try {
            // 这里我们需要 一个DictMapper 这里plus帮我们注入了 所以直接可以写baseMapper
            EasyExcel
                    .read(file.getInputStream(), DictEeVo.class, new DictListener(baseMapper))
                    .sheet()
                    .doRead();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 判断 id下面是否有子节点
     *
     * @param id
     * @return
     */
    public boolean isChildren(Long id) {
        QueryWrapper<Dict> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id", id);
        Integer count = baseMapper.selectCount(wrapper);
        return count > 0;
    }

    /**根据 dictcode和value查询
     *
     * @param dictCode
     * @param value
     * @return
     */
    @Override
    public String getDictName(String dictCode, String value) {
        //如果dictCode为空，直接根据value查询
        if (StringUtils.isEmpty(dictCode)){
            //直接根据value查询
            Dict dict = baseMapper.selectOne(new QueryWrapper<Dict>()
                    .eq("value", value));
            if (null != dict){
                return dict.getName();
            }
        }else {
            //如果dictCode不为空,根据dictCode和value查询
            //根据dictCode从新dict对象，得到dict的id值
            Dict codeDict = baseMapper.selectOne(new QueryWrapper<Dict>().eq("dict_code", dictCode));
            Long parent_id = codeDict.getId();
            //根据prent_id和value进行查询
            Dict finalDict = baseMapper.selectOne(new QueryWrapper<Dict>()
                    .eq("parent_id", parent_id)
                    .eq("value", value));
            if (null != finalDict){
                return finalDict.getName();
            }
        }
        return "";
    }

    /**
     * 根据dictCode获取下级节点
     * @param dictCode
     * @return
     */
    @Override
    public List<Dict> findByDictCode(String dictCode) {
        //根据dictCode获取对应的id
        Dict codeDict = baseMapper.selectOne(new QueryWrapper<Dict>().eq("dict_code", dictCode));
        //根据id获取子节点
        if(null == codeDict) return null;
        return this.findChildData(codeDict.getId());
    }


}
