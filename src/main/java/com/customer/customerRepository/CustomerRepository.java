package com.customer.customerRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.customer.customerEntity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{

}
