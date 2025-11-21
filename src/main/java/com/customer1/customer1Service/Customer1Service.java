package com.customer1.customer1Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customer1.customer1Dao.Customer1Dao;
import com.customer1.customer1Entity.Customer1;

@Service
public class Customer1Service {

	@Autowired
	Customer1Dao cd;

	public String postAll(List<Customer1> a) {
		return cd.postAll(a);
	}
}
