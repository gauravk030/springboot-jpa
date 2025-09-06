package com.test.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.test.dao.DocketDao;
import com.test.entity.Docket;

/**
 * @author Gaurav Khairnar
 * @Date 20/07/18
 * 
 */

/*
 * Combination of Controller and ReponseBody 
 * @Restcontoller = @Controller + @ReponseBody 
 */
@RestController // Purpose to write data into http reponse body in the form of json and xml etc.
@RequestMapping(value = "/")
public class DocketController {

	private Logger log = LoggerFactory.getLogger(getClass());

	@Autowired
	DocketDao docketDaoImpl;

	
	/**
	 * @param docket
	 * @description create a new docket 
	 */
	@RequestMapping(value = "/create", method = RequestMethod.POST)
	public Docket addNewUsers(@RequestBody Docket docket) {
		log.info("Create new docket");
		return docketDaoImpl.addDocket(docket);
	}

	
	/**
	 * @return list of Object of type Docket
	 * @description get All Dockects
	 */
	@RequestMapping(value = "/dockets", method = RequestMethod.GET)
	public List<Docket> getAllDockets() {
		log.info("fetching all dockets.");
		return docketDaoImpl.getAllDockets();
	}

	
	/**
	 * @param docketId
	 * @return Object of type Docket
	 * @description get Docket using Id
	 */
	@RequestMapping(value = "/{docketId}", method = RequestMethod.GET)
	public Docket getDocket(@PathVariable String docketId) {
		log.info("fetching docket using Id", docketId);
		return docketDaoImpl.getDocketById(docketId);
	}

}
