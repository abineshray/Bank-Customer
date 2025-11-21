package com.customer.customerService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customer.customerDao.CustomerDao;
import com.customer.customerEntity.Customer;

@Service
public class CustomerService {

	@Autowired
	CustomerDao cd;

	public String postAll(List<Customer> a) {
		return cd.postAll(a);
	}

	public List<Customer> getAll() {
		return cd.getAll();
	}
}
