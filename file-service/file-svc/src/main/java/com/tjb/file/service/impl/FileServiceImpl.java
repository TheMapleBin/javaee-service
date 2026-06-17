package com.tjb.file.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.file.config.MinioProperties;
import com.tjb.file.entity.File;
import com.tjb.file.mapper.FileMapper;
import com.tjb.file.service.FileService;
import io.minio.*;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * 文件管理表 服务层实现。
 *
 * @author tjb
 * @since 2026-04-16
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements FileService {
    private final MinioClient client;
    private final MinioProperties properties;

    public FileServiceImpl(MinioClient client, MinioProperties properties) {
        this.client = client;
        this.properties = properties;
    }

    @Override
    @Transactional
    public Integer upload(MultipartFile multipartFile) {
        if (multipartFile == null || multipartFile.isEmpty()) {
            throw new IllegalArgumentException("文件不能为空");
        }
        LocalDate now = LocalDate.now();
        String prefix = now.getYear() + "/" + now.getMonthValue() + "/" + now.getDayOfMonth();
        String originalFileName = StringUtils.hasText(multipartFile.getOriginalFilename()) ? multipartFile.getOriginalFilename() : "file";
        String storageFileName = prefix + "/" + UUID.randomUUID() + "-" + originalFileName;
        String contentType = StringUtils.hasText(multipartFile.getContentType()) ? multipartFile.getContentType() : "application/octet-stream";
        File file = File.builder()
                .originalFileName(originalFileName)
                .storagePrefix(prefix)
                .storageFileName(storageFileName)
                .fileSize(multipartFile.getSize())
                .contentType(contentType)
                .build();
        save(file);
        try {
            client.putObject(PutObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName())
                    .stream(multipartFile.getInputStream(), multipartFile.getSize(), 0L)
                    .contentType(contentType)
                    .build());
        } catch (Exception ex) {
            throw new IllegalStateException("文件上传失败", ex);
        }
        return file.getId();
    }

    @Override
    public void saveFiles(List<Integer> ids, String moduleName, String moduleId) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (Integer id : ids) {
            File file = getById(id);
            if (file == null) {
                throw new IllegalArgumentException("文件不存在");
            }
            if (StringUtils.hasText(file.getModuleName()) || StringUtils.hasText(file.getModulePrimaryKey())) {
                throw new IllegalArgumentException("文件已被绑定");
            }
            file.setModuleName(moduleName);
            file.setModulePrimaryKey(moduleId);
            updateById(file);
        }
    }

    @Override
    public void download(Integer id, HttpServletResponse response) {
        File file = getById(id);
        if (file == null) {
            throw new IllegalArgumentException("文件不存在");
        }
        try (GetObjectResponse object = client.getObject(GetObjectArgs.builder()
                .bucket(properties.getBucketName())
                .object(file.getStorageFileName())
                .build())) {
            byte[] bytes = object.readAllBytes();
            response.setContentType(file.getContentType());
            response.setContentLength(bytes.length);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            ServletOutputStream outputStream = response.getOutputStream();
            outputStream.write(bytes);
        } catch (Exception ex) {
            throw new IllegalStateException("文件下载失败", ex);
        }
    }

    @Override
    public List<File> listByModule(String moduleName, String moduleId) {
        return mapper.selectListByQuery(
            QueryWrapper.create()
                .where("module_name = {0}", moduleName)
                .where("module_primary_key = {0}", moduleId)
        );
    }

    @Override
    public void delete(Integer id) {
        File file = getById(id);
        if (file == null) {
            return;
        }
        removeById(id);
        try {
            client.removeObject(RemoveObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName()).build());
        } catch (Exception ex) {
            throw new IllegalStateException("文件删除失败", ex);
        }
    }
}
