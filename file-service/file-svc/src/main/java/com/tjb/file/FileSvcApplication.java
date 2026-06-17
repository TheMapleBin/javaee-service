package com.tjb.file;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author tjb
 * @since 2026-05-14
 */
@SpringBootApplication
@EnableDubbo
@MapperScan("com.tjb.file.mapper")
public class FileSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(FileSvcApplication.class, args);
    }
}
