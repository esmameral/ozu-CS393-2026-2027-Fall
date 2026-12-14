package com.ozyegin.banking.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozyegin.banking.dto.MakeTransactionDTO;
import com.ozyegin.banking.dto.TransactionResponseDTO;
import com.ozyegin.banking.dto.TransactionSum;
import com.ozyegin.banking.mapper.TransactionMapper;
import com.ozyegin.banking.model.BankAccount;
import com.ozyegin.banking.model.DepositTransaction;
import com.ozyegin.banking.model.Transaction;
import com.ozyegin.banking.model.WithdrawalTransaction;
import com.ozyegin.banking.repository.BankAccountRepository;
import com.ozyegin.banking.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
	@Autowired
	TransactionRepository repo;
	
	@Autowired
	BankAccountRepository accRepo;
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

	

	@Transactional
	public int makeTransaction(MakeTransactionDTO req) {
		Transaction trx=null;
		Optional<BankAccount> opt =accRepo.findById(req.getAccountId());
		if(opt.isEmpty()) {
			throw new RuntimeException("Account not found");
		}
		BankAccount acc=opt.get();
		if (req.getType().equals("Deposit")) {
			trx = new DepositTransaction(req.getAmount(), "web");
		} else {
			trx = new  WithdrawalTransaction(req.getAmount(), 0);
		}

		acc.post(trx);
		repo.save(trx);
		accRepo.save(acc);
		return trx.getId();
	}

}
