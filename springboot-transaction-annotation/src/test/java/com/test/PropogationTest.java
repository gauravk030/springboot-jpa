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
import com.test.model.Order;
import com.test.model.Product;
import com.test.service.OrderService;
import com.test.service.ReportService;

@ActiveProfiles("test")
@SpringBootTest
@Import({
    AppConfig.class,
    DataSourceAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class PropogationTest {

	@Autowired
	private OrderService orderService;
	
	@Autowired
	private ReportService reportService;
	
	/*************for MANDATORY *************/
    @Test
    void placeOrder() {
    	Product product = new Product(101L,"Mobile",10); 
    	orderService.placeOrder(product);
    }
    
    @Test
    void placeOrderWithoutTx() {
    	Product product = new Product(101L,"Mobile",10); 
    	orderService.placeOrderWithoutTx(product);
    }
    
    /*************for NEVER *************/
    @Test
    void findProductsRepeatableRead() {
    	reportService.generateReport("payment");
    }
    
    /*************for NESTED *************/
    @Test
    void confirmOrder() {
    	Product product = new Product(101L,"Mobile",10); 
    	Order order = new Order(1001L,product,true,true);
    	orderService.confirmOrder(order);
    }
}