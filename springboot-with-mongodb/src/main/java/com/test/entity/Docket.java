package com.test.entity;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.mongodb.lang.NonNull;

@Document
public class Docket {

	@Indexed(name="docket_index",unique = true)
	@Field("docket_id")
	@NonNull
	private String docketId;
	
	@Field("name")
	private String name;
	
	public String getDocketId() {
		return docketId;
	}
	public void setDocketId(String docketId) {
		this.docketId = docketId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
