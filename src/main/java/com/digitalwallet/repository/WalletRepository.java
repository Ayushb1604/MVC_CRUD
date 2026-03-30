package com.digitalwallet.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.digitalwallet.entity.Transactions;
import com.digitalwallet.entity.User;

@Repository
public class WalletRepository {

	@Autowired
	private SessionFactory sessionFactory;

	public String addUser(User user) {

		sessionFactory.getCurrentSession().persist(user);

		return "User added successfully";

	}

	@SuppressWarnings("deprecation")
	public String addUserBalance(int userId, int additionalBalance) {

		Session session = sessionFactory.getCurrentSession();
		String hql = "UPDATE User u " + "SET u.walletBalance = u.walletBalance + :amount " + "WHERE u.userId = :id";

		session.createQuery(hql).setParameter("amount", additionalBalance).setParameter("id", userId).executeUpdate();
		return "Updated Balance for User Id: " + userId;
	}

	public String createTransaction(int senderId, int receiverId, int amount, String paymentType) {
		Session session = sessionFactory.getCurrentSession();
		User sender = session.get(User.class, senderId);
		User receiver = session.get(User.class, receiverId);
		Transactions transaction = new Transactions(amount, sender, receiver, "Credit card");
		session.persist(transaction);
		return null;
	}

	public List<Transactions> getAllTranasactions() {
		try {
			Session session = sessionFactory.getCurrentSession();

			String hql = "from Transactions";
			Query<Transactions> query = session.createQuery(hql, Transactions.class);

			return (List<Transactions>) query.list();

		} catch (Exception e) {

			System.out.println(e);
			System.out.println("Could not fetch all the tranasctions.");
			return null;
		}
	}

	public List<Transactions> getAllTranasactionsof(int id) {
		try {
			Session session = sessionFactory.getCurrentSession();

			String hql = "from Transactions t where t.sender.userId= :id or t.receiver.userId= :id";
			Query<Transactions> query = session.createQuery(hql, Transactions.class);
			query.setParameter("id", id);

			return (List<Transactions>) query.list();

		} catch (Exception e) {

			System.out.println(e);
			System.out.println("Could not fetch all the transactions.");
			return null;
		}
	}
	
	public String deleteUser(int id) {
		Session session = sessionFactory.getCurrentSession();
		
		if (session.get(User.class, id) != null) {
	        try {
	            // Set sender to NULL using subquery
	            session.createMutationQuery(
	                "UPDATE Transactions t SET t.sender = NULL " +
	                "WHERE t.sender.userId IN (SELECT u.userId FROM User u WHERE u.userId = :id)")
	                .setParameter("id", id)
	                .executeUpdate();

	            // Set receiver to NULL using subquery
	            session.createMutationQuery(
	                "UPDATE Transactions t SET t.receiver = NULL " +
	                "WHERE t.receiver.userId IN (SELECT u.userId FROM User u WHERE u.userId = :id)")
	                .setParameter("id", id)
	                .executeUpdate();

	            // Delete the user
	            session.createMutationQuery(
	                "DELETE FROM User u WHERE u.userId = :id")
	                .setParameter("id", id)
	                .executeUpdate();

	            return "User deleted successfully";
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "User with user Id: " + id + " could not be deleted.";
	        }
		} else {
			return "User not found";
		}
	}

}
