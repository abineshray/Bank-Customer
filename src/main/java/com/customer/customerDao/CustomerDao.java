package com.customer.customerDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.customer.customerEntity.Customer;
import com.customer.customerRepository.CustomerRepository;

@Repository
public class CustomerDao {

	@Autowired
	CustomerRepository cr;

	public String postAll(List<Customer> a) {
		cr.saveAll(a);
		return "Posted Successfully";
	}

	public List<Customer> getAll() {
		return cr.findAll();
	}
}
