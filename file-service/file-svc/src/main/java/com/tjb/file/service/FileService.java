package com.tjb.file.service;

import com.mybatisflex.core.service.IService;
import com.tjb.file.entity.File;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件管理表 服务层。
 *
 * @author tjb
 * @since 2026-04-16
 */
public interface FileService extends IService<File> {

    Integer upload(MultipartFile multipartFile);

    void saveFiles(List<Integer> ids, String moduleName, String moduleId);

    void download(Integer id, HttpServletResponse response);

    void delete(Integer id);

    /**
     * 按模块查询文件列表
     */
    List<File> listByModule(String moduleName, String moduleId);
}
