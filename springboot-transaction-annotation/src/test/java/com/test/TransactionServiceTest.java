package com.test;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import com.test.config.AppConfig;
import com.test.model.User;
import com.test.repository.UserRepository;
import com.test.service.UserService;

@ActiveProfiles("test")
@SpringBootTest
@Import({
    AppConfig.class,
    DataSourceAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TransactionServiceTest {

    @Autowired
    private UserService service;

    @Autowired
    private UserRepository userRepository;

    @Test
    void whenNoError_thenCommitHappens() {
        List<User>users =  service.getAll();

        // Assert that the row exists
        Assertions.assertEquals(1, users.size());
    }

    @Test
    void whenNoException_thenCommitHappens() {
        User user = new User();
        user.setName("Gaurav");
        user.setLocation("Pune");

        service.saveUser(user);

        long count = userRepository.count();
        Assertions.assertEquals(1, count, "Transaction should commit and persist the user");
    }

    @Test
    void whenException_thenRollbackHappens() {
        try {
            User user = new User();
            user.setName("John");
            user.setLocation("New York");
            service.saveUserAndThrow(user); // method that calls saveUser then throws Exception
        } catch (Exception ignored) {}

        long count = userRepository.count();
        Assertions.assertEquals(0, count, "Transaction should rollback and not persist the user");
    }
}