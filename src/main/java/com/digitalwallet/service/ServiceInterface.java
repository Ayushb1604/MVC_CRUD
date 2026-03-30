package com.digitalwallet.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.digitalwallet.entity.Transactions;
import com.digitalwallet.entity.User;

@Component
public interface ServiceInterface {

	String addUser(User user);
	
	String addUserBalance(int userId, int additionalBalance);
	
	String createTransaction(int senderId, int receiverId, int amount, String paymentType);

	List<Transactions> getAllTransactions();
	
	public List<Transactions> getAllTranasactionsof(int id);
	
	public String deleteUser(int id);
	
}
