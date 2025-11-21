package com.useBank.restTemplate;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.useBank.pojoBank.PojoBank;
import com.useBank.pojoCustomer.PojoCustomer;

@RestController
public class RestTemplateController {

	@Autowired
	RestTemplate rt;
	
	@GetMapping(value = "getBranchName")
	public List<PojoCustomer> getBranchName() {
		
		String url1 = "http://localhost:8080/getAll";//get all bank details
		String url2 = "http://localhost:8080/getBranchNameFromIfscCode/";// get details from ifsc codes
		String url3 = "http://localhost:8081/getAll";// get all customer details
		
		List<PojoBank> x1 = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoBank>>() {}).getBody();
		List<PojoCustomer> x2 = rt.exchange(url3, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoCustomer>>() {}).getBody();
		
		
		x1.forEach(a->{
			String b = rt.exchange(url2 + a.getBranchIfscCode(), HttpMethod.GET, null, String.class).getBody();
			x2.forEach((c->{
				if(a.getBranchIfscCode().equalsIgnoreCase(c.getBranchIfscCode())) {
					c.setBranchName(b);
				}
			}));
			
		});			
		return x2;
	}
	
	
	@PostMapping(value = "postBrachName")
	public String postBranchName() {
		String url1 = "http://localhost:8080/getAll";//get all bank details
		String url2 = "http://localhost:8080/getBranchNameFromIfscCode/";// get details from ifsc codes
		String url3 = "http://localhost:8081/getAll";// get all customer details
		String url4 = "http://localhost:8081/postAll";// post all method for customer details
		
		List<PojoBank> x1 = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoBank>>() {}).getBody();
		List<PojoCustomer> x2 = rt.exchange(url3, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoCustomer>>() {}).getBody();
		
		
		x1.forEach(a->{
			String b = rt.exchange(url2 + a.getBranchIfscCode(), HttpMethod.GET, null, String.class).getBody();
			x2.forEach((c->{
				if(a.getBranchIfscCode().equalsIgnoreCase(c.getBranchIfscCode())) {
					c.setBranchName(b);
				}
			}));
		});		
		
		rt.postForObject(url4, x2, String.class);
		
		return "Branch Name Posted Successfully";
	}
}
