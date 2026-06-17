package com.tjb.file.controller;

import com.tjb.file.entity.File;
import com.tjb.file.service.FileService;
import com.tjb.tms.common.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author tjb
 * @since 2026-04-16
 */
@RestController
@RequestMapping("/v1/file")
public class FileController {
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/uploading")
    public ApiResponse<Integer> upload(@RequestParam("file") MultipartFile multipartFile) {
        return ApiResponse.ok(fileService.upload(multipartFile));
    }

    @GetMapping("/downloading")
    public void download(@RequestParam("id") Integer id, HttpServletResponse response) {
        fileService.download(id, response);
    }

    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        fileService.delete(id);
        return ApiResponse.ok();
    }

    @GetMapping("/list")
    public ApiResponse<List<File>> listByModule(
        @RequestParam String moduleName,
        @RequestParam String moduleId) {
        return ApiResponse.ok(fileService.listByModule(moduleName, moduleId));
    }
}
