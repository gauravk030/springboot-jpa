package com.test.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.test.entity.Docket;

@Repository
public interface DocketDao {
	
	List<Docket> getAllDockets();
	Docket getDocketById(String docketId);
	Docket addDocket(Docket docket);

}
