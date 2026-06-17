package com.tjb.tms.order;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author tjb
 * @since 2026-04-02
 */
@SpringBootApplication
@ComponentScan("com.tjb.tms")
@MapperScan("com.tjb.tms.*.mapper")
public class OrderSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderSvcApplication.class, args);
    }
}