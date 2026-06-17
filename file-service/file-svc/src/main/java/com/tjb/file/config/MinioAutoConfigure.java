package com.tjb.file.config;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author tjb
 * @since 2026-04-16
 */
@Configuration
public class MinioAutoConfigure {

    private final MinioClient minioClient;
    private final MinioProperties properties;

    public MinioAutoConfigure(MinioProperties properties) {
        this.minioClient = MinioClient.builder()
                .endpoint(properties.getEndpoint())
                .credentials(properties.getAccessKey(), properties.getSecretKey())
                .build();
        this.properties = properties;
    }

    @Bean
    public MinioClient minioClient() {
        return this.minioClient;
    }

    @PostConstruct
    public void initBucket() throws Exception {
        boolean exists = minioClient.bucketExists(
            BucketExistsArgs.builder().bucket(properties.getBucketName()).build());
        if (!exists) {
            minioClient.makeBucket(
                MakeBucketArgs.builder().bucket(properties.getBucketName()).build());
        }
    }
}
