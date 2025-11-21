package com.customer1.customer1Controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.customer1.customer1Entity.Customer1;
import com.customer1.customer1Service.Customer1Service;

@RestController
public class Customer1Controller {

	@Autowired
	Customer1Service cs;
	
	@PostMapping(value = "postAll")
	public String postAll(@RequestBody List<Customer1> a) {
		return cs.postAll(a);
	}
}
