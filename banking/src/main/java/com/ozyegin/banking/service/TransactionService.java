package com.ozyegin.banking.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ozyegin.banking.dto.TransactionResponseDTO;
import com.ozyegin.banking.dto.TransactionSum;
import com.ozyegin.banking.mapper.TransactionMapper;
import com.ozyegin.banking.model.Transaction;
import com.ozyegin.banking.repository.TransactionRepository;

@Service
public class TransactionService {
	@Autowired
	TransactionRepository repo;
	
	public List<Transaction> getTransactionsGreaterThan(double amount){
		return repo.getTransactionsByAmount(amount);
		
	}
	
	public List<TransactionResponseDTO> getStatement(String owner){
		List<Transaction>	list=	repo.getAllByAccountOwner(owner);
		List<TransactionResponseDTO> dtoList=new ArrayList<TransactionResponseDTO>();
		for (Transaction transaction : list) {
			dtoList.add(TransactionMapper.transactionToTransactionResponseDTO(transaction));
		}
		return dtoList;
		
	}
	
	public List<TransactionSum> getTransactionOwnerAndBalance(String name){
		return repo.findAllByAccountOwner(name);
	}
	
	public String deleteTransaction(int id) {
		System.out.println(id);
		repo.deleteById(id);
		return "success";
	}

}
