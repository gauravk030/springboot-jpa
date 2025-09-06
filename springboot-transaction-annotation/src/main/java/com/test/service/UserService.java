package com.test.service;

import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.test.model.User;
import com.test.repository.UserRepository;


@Service
public class UserService{
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
    private AuditLogService auditLogService;
	
	@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
	public List<User> getAll(){
		return userRepository.findAll();
	}
	
	//@Transactional(isolation = Isolation.READ_UNCOMMITTED)
	//@Transactional(propagation = Propagation.REQUIRED)
	//@Transactional(label = {"Write the Transaction description for the method."})
	//@Transactional(noRollbackFor = {NullPointerException.class, ClassCastException.class})
	//@Transactional(rollbackForClassName = {"NullPointerException", "ClassCastException"})
	//@Transactional(timeout = 40)
	//@Transactional(timeoutString = "40")
	//@Transactional(transactionManager = "myTransactionManager")
	@Transactional(
			transactionManager = "myTransactionManager",
		    isolation = Isolation.READ_UNCOMMITTED,
		    propagation = Propagation.REQUIRED,
		    rollbackFor = Exception.class
	)
	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	/*
	 * Dont use
	 * @Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.SERIALIZABLE)
	 * REQUIRES_NEW → this order is committed even if the parent transaction fails.
	 * SERIALIZABLE → database performance degraded due to excessive locking.
	 */
	
	/*Note:
	     Dangerous in most cases:
		 At this level, your transaction can see dirty reads (uncommitted data from other transactions).
		 Use only if you have a performance-critical read and you are absolutely 
		 fine with possible “dirty”/inconsistent data.
		 Most apps should stick to READ_COMMITTED (the DB default).
		 isolation = Isolation.READ_UNCOMMITTED  Dangerous to use
	 */
	@Transactional(
		    transactionManager = "myTransactionManager",
		    isolation = Isolation.READ_COMMITTED, // safer default
		    propagation = Propagation.REQUIRED,
		    rollbackFor = SQLException.class,
		    timeout = 30
	)	
	public User saveUserAndThrow(User user){
	    userRepository.save(user);
	    auditLogService.log("Save user", user.getName(),"Registerd new user");
	    // simulate failure
        throw new RuntimeException("User registered unsuccessfully...");
	}

}