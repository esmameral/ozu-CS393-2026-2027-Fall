package com.ozyegin.banking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozyegin.banking.dto.TransactionResponseDTO;
import com.ozyegin.banking.dto.TransactionSum;
import com.ozyegin.banking.model.ErrorDetails;
import com.ozyegin.banking.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	
	@Autowired
	TransactionService service;
	
	@GetMapping("/{name}")
	public List<TransactionSum> getAllTransactions(@PathVariable("name") String owner){
		return service.getTransactionOwnerAndBalance(owner);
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
