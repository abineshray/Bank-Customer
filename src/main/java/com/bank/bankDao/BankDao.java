package com.bank.bankDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bank.bankEntity.Bank;
import com.bank.bankRepository.BankRepository;

@Repository
public class BankDao {

	@Autowired
	BankRepository br;

	public String postAll(List<Bank> a) {
		br.saveAll(a);
		return "Posted Successfully";
	}

	public List<Bank> getAll() {
		return br.findAll();
	}

	public String getBranchNameFromIfscCode(String a) {
		return br.getBranchNameFromIfscCode(a);
	}
}
