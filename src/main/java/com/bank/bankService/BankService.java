package com.bank.bankService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.bankDao.BankDao;
import com.bank.bankEntity.Bank;

@Service
public class BankService {

	@Autowired
	BankDao bd;

	public String postAll(List<Bank> a) {
		return bd.postAll(a);
	}

	public List<Bank> getAll() {
		return bd.getAll();
	}

	public String getBranchNameFromIfscCode(String a) {
		return bd.getBranchNameFromIfscCode(a);
	}
}
