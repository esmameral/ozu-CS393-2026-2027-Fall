package com.ozyegin.banking.mapper;

import java.text.SimpleDateFormat;

import com.ozyegin.banking.dto.TransactionResponseDTO;
import com.ozyegin.banking.model.Transaction;

public class TransactionMapper {

	public static TransactionResponseDTO transactionToTransactionResponseDTO(Transaction trx) {
		TransactionResponseDTO dto = new TransactionResponseDTO();

		dto.setAmount(trx.getAmount());
		dto.setType(trx.getType());
		dto.setAdditionalInfo(trx.getAdditionalInfo());
		SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		dto.setDate(df.format(trx.getDate()));
		return dto;
	}
}
