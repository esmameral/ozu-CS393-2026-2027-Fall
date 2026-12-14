package com.ozyegin.banking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozyegin.banking.dto.MakeTransactionDTO;
import com.ozyegin.banking.dto.TransactionResponseDTO;
import com.ozyegin.banking.dto.TransactionSum;
import com.ozyegin.banking.exception.MissingFieldsException;
import com.ozyegin.banking.model.DepositTransaction;
import com.ozyegin.banking.model.ErrorDetails;
import com.ozyegin.banking.model.Transaction;
import com.ozyegin.banking.model.WithdrawalTransaction;
import com.ozyegin.banking.service.AccountService;
import com.ozyegin.banking.service.TransactionService;

@RestController
@RequestMapping("/transactions")
@CrossOrigin
public class TransactionController {
	
	@Autowired
	TransactionService service;
	


	
	@GetMapping("/{name}")
	public List<TransactionSum> getAllTransactions(@PathVariable("name") String owner){
		return service.getTransactionOwnerAndBalance(owner);
	}
	
	@PostMapping()
	public ResponseEntity<?> makeTransaction(@RequestBody MakeTransactionDTO req) {
		if(req.getType().isEmpty()||req.getAmount()==0||req.getAccountId()==0) {
			throw new MissingFieldsException("Amount and owner are required");
		}
		else {
			int transactionId=service.makeTransaction(req);
			return ResponseEntity.status(HttpStatus.OK).body(Map.of("id", transactionId));
		}		
		
	}
	
	

	
	@GetMapping("/{name}/statement")
	public ResponseEntity<?> getTransactionStatement(@PathVariable("name") String owner){
		List<TransactionResponseDTO> list=service.getStatement(owner);
		if(!list.isEmpty())
			return ResponseEntity.status(HttpStatus.OK).body(list);
		else
		{
			ErrorDetails d=new ErrorDetails();
			d.setStatusCode(HttpStatus.NOT_FOUND.value());
			d.setDetails("No related transactions");
			d.setException(" ");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(d);
		}
		
	}
	
	@DeleteMapping("/{transactionId}")
	public String deleteTransaction(@PathVariable("transactionId") int id) {
		System.out.println(id);
		return service.deleteTransaction(id);
		
		
	}

}
