package com.digitalwallet.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.digitalwallet.entity.Transactions;
import com.digitalwallet.entity.User;
import com.digitalwallet.repository.WalletRepository;

@Transactional
@org.springframework.stereotype.Service
public class Service implements ServiceInterface {

	private WalletRepository walletRepository;

	private SessionFactory sessionFactory;

	@Autowired
	Service(WalletRepository walletRepository, SessionFactory sessionFactory) {
		this.walletRepository = walletRepository;
		this.sessionFactory = sessionFactory;
	}

	@Override
	public String addUser(User user) {
		try {
			walletRepository.addUser(user);
			System.out.println("Service called.");
			return "User added succesfully.";
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Service layer failed");
		}
		return null;
	}

	@Override
	public String addUserBalance(int userId, int additionalBalance) {
		Session session = sessionFactory.getCurrentSession();
		User user = session.get(User.class, userId);
		if (user == null) {
			return "No user found";
		} else {
			try {
				walletRepository.addUserBalance(userId, additionalBalance);
				System.out.println("Service called.");
				return "Balance updated succesfully.";
			} catch (Exception e) {
				System.out.println(e);
				System.out.println("Service layer failed");
			}
		}
		session.close();
		return "Something went wrong";
	}

	@Override
	public String createTransaction(int senderId, int receiverId, int amount, String paymentType) {
		try {
			Session session = sessionFactory.getCurrentSession();
			User sender = session.get(User.class, senderId);
			User receiver = session.get(User.class, receiverId);
			if (sender == null) {
				return "Sender does not exist...";
			} else if (receiver == null) {
				return "Receiver does not exist...";
			} else if (sender.getWalletBalance() < amount) {
				return "Insufficient Balance";
			} else {
				try {
					walletRepository.createTransaction(senderId, receiverId, amount, paymentType);
					System.out.println("Transaction Service called.");
					sender.setWalletBalance(sender.getWalletBalance() - amount);
					receiver.setWalletBalance(amount + receiver.getWalletBalance());
					return "Transaction is succesfull";
				} catch (Exception e) {
					System.out.println(e);
					System.out.println("Service layer failed");
				}
			}
		} catch (Exception e) {
			return "Something went wrong";
		}
		return null;
	}

	public List<Transactions> getAllTransactions() {
		try {
			if (walletRepository.getAllTranasactions() == null) {
				System.out.println("No transactions availble.");
				return null;
			} else {
				return walletRepository.getAllTranasactions();
			}
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Could not fetch all the transactions");
			return null;
		}
	}
	
	
	public List<Transactions> getAllTranasactionsof(int id){
		try {
			if (walletRepository.getAllTranasactionsof(id) == null) {
				System.out.println("No transactions availble.");
				return null;
			} else {
				return walletRepository.getAllTranasactionsof(id);
			}
		} catch (Exception e) {
			System.out.println(e);
			System.out.println("Could not fetch all the transactions");
			return null;
		}
	}
	
	public String deleteUser(int id) {
		try {
			if (walletRepository.deleteUser(id) == null) {
				return "No user of such id is available.";
			} else {
				return walletRepository.deleteUser(id);
			}
		} catch (Exception e) {
			System.out.println(e);
			return "Could not delete user...";
		}
	}

}
