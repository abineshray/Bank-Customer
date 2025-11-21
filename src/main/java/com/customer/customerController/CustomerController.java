package com.customer.customerController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.customer.customerEntity.Customer;
import com.customer.customerService.CustomerService;

@RestController
public class CustomerController {

	@Autowired
	CustomerService cs;
	
	@PostMapping(value = "postAll")
	public String postAll(@RequestBody List<Customer> a) {
		return cs.postAll(a);
	}
	
	@GetMapping(value = "getAll")
	public List<Customer> getAll(){
		return cs.getAll();
	}
}
