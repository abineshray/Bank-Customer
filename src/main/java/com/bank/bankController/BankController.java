package com.bank.bankController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bankEntity.Bank;
import com.bank.bankService.BankService;

@RestController
public class BankController {

	@Autowired
	BankService bs;
	
	@PostMapping(value = "postAll")
	public String postAll(@RequestBody List<Bank> a) {
		return bs.postAll(a);
	}
	
	@GetMapping(value = "getAll")
	public List<Bank> getAll(){
		return bs.getAll();
	}
	
	@GetMapping(value = "getBranchNameFromIfscCode/{a}")
	public String getBranchNameFromIfscCode(@PathVariable String a) {
		return bs.getBranchNameFromIfscCode(a);
	}
}
