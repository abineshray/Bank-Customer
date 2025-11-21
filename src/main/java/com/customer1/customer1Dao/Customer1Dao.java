package com.customer1.customer1Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import com.customer1.customer1Entity.Customer1;
import com.customer1.customer1Repository.Customer1Repository;

@Repository
public class Customer1Dao {

	@Autowired
	Customer1Repository cd;
	
	@Autowired
	RestTemplate rt;

	@PostMapping(value = "postAll")
	public String postAll(List<Customer1> a) {
		
		String url1 = "http://localhost:8080/getBranchNameFromIfscCode/";// get details from ifsc codes
		
		a.forEach(b->{
			String c = rt.exchange(url1 + b.getBranchIfscCode(), HttpMethod.GET, null, String.class).getBody();
			b.setBranchName(c);
		});
		
		cd.saveAll(a);
		return "Posted Succesfully with Branch Name";
	}
}
