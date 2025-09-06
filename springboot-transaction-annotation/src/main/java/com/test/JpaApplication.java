package com.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

 
/**
 * @author Gaurav Khairnar
 * @Dates
 * @description 
 */
@SpringBootApplication
//If you want manual factory and manager
@EnableJpaRepositories(
	    basePackages = "com.test.repository",
	    entityManagerFactoryRef = "myEntityManagerFactory",
	    transactionManagerRef = "myTransactionManager"
	)
@EntityScan(basePackages = "com.test.model") 
public class JpaApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }

}