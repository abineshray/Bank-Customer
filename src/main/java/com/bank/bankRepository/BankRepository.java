package com.bank.bankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.bank.bankEntity.Bank;

public interface BankRepository extends JpaRepository<Bank, Integer>{

	@Query(value = "select branch_name from bank.bank_details where branch_ifsc_code = ?1", nativeQuery = true)
	String getBranchNameFromIfscCode(String a);

}
