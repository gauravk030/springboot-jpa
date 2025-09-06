package com.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cache.annotation.EnableCaching;

 
/**
 * @author Gaurav Khairnar
 * @Dates
 * @description 
 */
@SpringBootApplication(scanBasePackages = "com.test")
@EnableCaching
public class JpaApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }

}