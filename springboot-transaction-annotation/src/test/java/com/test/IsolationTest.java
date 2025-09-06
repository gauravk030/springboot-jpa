package com.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import com.test.config.AppConfig;
import com.test.service.BankService;
import com.test.service.ProductService;

@ActiveProfiles("test")
@SpringBootTest
@Import({
    AppConfig.class,
    DataSourceAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class IsolationTest {

	@Autowired
    private BankService bankService;
	
	@Autowired
    private ProductService productService;

    @Test
    void withdraw() {
    	bankService.withdraw(1L, 600);
    }
    
    @Test
    void checkBalance() {
    	bankService.checkBalance(1L);
    }
    
    @Test
    void findProductsRepeatableRead() {
    	productService.findProductsRepeatableRead();
    }
    
    @Test
    void findProductsSerializable() {
    	productService.findProductsSerializable();
    }
}
