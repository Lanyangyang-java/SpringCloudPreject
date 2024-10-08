package com.chq.yygh.oss.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * @title upload
 * @Author: 常豪强
 * @create 2024/9/30 18:31
 **/
public interface FileService {
    //上传文件到阿里云oss
    String upload(MultipartFile file);
}
