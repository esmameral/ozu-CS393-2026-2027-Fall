package com.ozyegin.banking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "D_TRX_LIST")
//@DiscriminatorValue(value="D")
public class DepositTransaction extends Transaction {
	private String channel;

	public DepositTransaction() {
		super();
	}

	public DepositTransaction(double amount, String channel) {
		super(amount);
		this.setChannel(channel);
	}

	@Override
	public void update(BankAccount account) {
		account.credit(this.getAmount());

	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	@Override
	public String getType() {
		
		return "Deposit";
	}

	@Override
	public String getAdditionalInfo() {
		
		return "Channel:"+channel;
	}

	
}
