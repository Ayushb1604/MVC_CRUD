package com.digitalwallet.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digitalwallet.entity.Transactions;
import com.digitalwallet.entity.User;
import com.digitalwallet.service.ServiceInterface;

@RequestMapping("/wallet")
@RestController
public class Controller implements ControllerInterface {

	private ServiceInterface service;

	@Autowired
	Controller(ServiceInterface service) {
		this.service = service;
		System.out.println("Controller called");
	}

	@Override
	@PostMapping("/adduser")
	public String addUser(@RequestBody User user) {
		try {
			service.addUser(user);
			return "User added succesfully";
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Error occured");
		}
		return "User not added";
	}

	@PutMapping("/adduserbalance")
	@Override
	public String addUserBalance(@RequestParam("userId") int userId,
			@RequestParam("additionalBalance") int additionalBalance) {
		try {
			service.addUserBalance(userId, additionalBalance);
			return "Balance was added to user's account succesfully";
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Error occured");
		}
		return "Update unsuccessfull";

	}

	@PostMapping("/createtransaction")
	@Override
	public String createTransaction(@RequestParam("senderId") int senderId, @RequestParam("receiverId") int receiverId,
			@RequestParam("amount") int amount, @RequestParam("paymentType") String paymentType) {
		try {
			return service.createTransaction(senderId, receiverId, amount, paymentType);
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Error occured");
			return "Transaction unsuccessfull";
		}
	}

	@GetMapping("/getalltransactions")
	@Override
	public List<Transactions> getAllTransactions() {
		try {
			return service.getAllTransactions();
		
		} catch (Exception e) {
			System.out.println("Could not get all the transactions");
			return null;
		}
	}
	
	@GetMapping("/getalltransactionsof/{id}")
	@Override
	public List<Transactions> getAllTranasactionsof(@PathVariable("id") int id){
		try {
			return service.getAllTranasactionsof(id);
		
		} catch (Exception e) {
			System.out.println("Could not get all the transactions");
			return null;
		}
	}
	
	@DeleteMapping("/deleteuser/{id}")
	public String deleteUser(@PathVariable("id") int id) {
		try {
			return service.deleteUser(id);
		
		} catch (Exception e) {
			return "Could not get all the transactions";
		}
	}
}
