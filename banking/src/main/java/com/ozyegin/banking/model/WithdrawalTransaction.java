package com.ozyegin.banking.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "W_TRX_LIST")
//@DiscriminatorValue(value="W")
public class WithdrawalTransaction extends Transaction {
	private double fee;

	public WithdrawalTransaction() {
		super();
		// TODO Auto-generated constructor stub
	}

	public WithdrawalTransaction(double amount, double fee) {
		super(amount);
		this.fee = fee;
	}

	@Override
	public void update(BankAccount account) {
		account.debit(this.getAmount());

	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}
	
	@Override
	public String getType() {
		
		return "Withdraw";
	}

	@Override
	public String getAdditionalInfo() {
		
		return "Fee:"+fee;
	}
}
