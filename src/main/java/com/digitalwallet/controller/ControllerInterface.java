package com.digitalwallet.controller;


import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.digitalwallet.entity.Transactions;
import com.digitalwallet.entity.User;

@RestController
public interface ControllerInterface {

	public String addUser(User user);
	
	public String addUserBalance(int userId, int additionalBalance);
	
	public String createTransaction(int senderId, int receiverId, int amount, String paymentType);
	
	public List<Transactions> getAllTransactions();
	
	public List<Transactions> getAllTranasactionsof(int id);
	
	public String deleteUser(int id);
	
}
