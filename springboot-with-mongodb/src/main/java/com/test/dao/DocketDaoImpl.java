package com.test.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.test.entity.Docket;

@Repository
public class DocketDaoImpl implements DocketDao{

	@Autowired
	private MongoTemplate mongoTemplate;

	
	@Override
	public List<Docket> getAllDockets() {
		
		return mongoTemplate.findAll(Docket.class);
	}

	@Override
	public Docket getDocketById(String docketId) {
		
		Query query = new Query();
		query.addCriteria(Criteria.where("docketId").is(docketId)); // create criteria to fetch particular Docket
        return mongoTemplate.findOne(query, Docket.class);
	}

	@Override
	public Docket addDocket(Docket docket) {
		
		return mongoTemplate.save(docket);
	}

}
