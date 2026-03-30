package com.digitalwallet.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table(name="user")
@Entity
public class User {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	
	@Column(name= "username", nullable = false)
	private String userName;
	
	@Column(name="useremail", unique = true, nullable = false)
	private String userEmail;
	
	@Column(name = "walletbalance", nullable = false)
	private int walletBalance;
	
	@OneToMany(mappedBy = "sender", fetch = FetchType.EAGER)
	@JsonIgnore
    private List<Transactions> sentTransactions;

    @OneToMany(mappedBy = "receiver", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Transactions> receivedTransactions;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public int getWalletBalance() {
		return walletBalance;
	}

	public void setWalletBalance(int walletBalance) {
		this.walletBalance = walletBalance;
	}

	public List<Transactions> getSentTransactions() {
		return sentTransactions;
	}

	public void setSentTransactions(List<Transactions> sentTransactions) {
		this.sentTransactions = sentTransactions;
	}

	public List<Transactions> getReceivedTransactions() {
		return receivedTransactions;
	}

	public void setReceivedTransactions(List<Transactions> receivedTransactions) {
		this.receivedTransactions = receivedTransactions;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", userEmail=" + userEmail + ", walletBalance="
				+ walletBalance + ", sentTransactions=" + sentTransactions + ", receivedTransactions="
				+ receivedTransactions + "]";
	}
    
    
}