package com.digitalwallet.entity;


import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "transactions")
@Entity
public class Transactions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int transactionId;
	
	@Column(name = "amount", nullable=false)
	private int amount;
	
	@ManyToOne
    @JoinColumn(name = "sender_id")
	@JsonIgnore
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    @JsonIgnore
    private User receiver;
    
    @Column(name = "paymenttype", nullable=false)
    private String paymentType;
    
    @CreationTimestamp
	@Column(name="created_at", updatable=false)
    private String Timestamp;
    
    

	public Transactions() {
		super();
	}



	public Transactions(int amount, User sender, User receiver, String paymentType) {
		super();
		this.amount = amount;
		this.sender = sender;
		this.receiver = receiver;
		this.paymentType = paymentType;
	}



	public int getTransactionId() {
		return transactionId;
	}



	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}



	public int getAmount() {
		return amount;
	}



	public void setAmount(int amount) {
		this.amount = amount;
	}



	public User getSender() {
		return sender;
	}



	public void setSender(User sender) {
		this.sender = sender;
	}



	public User getReceiver() {
		return receiver;
	}



	public void setReceiver(User receiver) {
		this.receiver = receiver;
	}



	public String getPaymentType() {
		return paymentType;
	}



	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}



	public String getTimestamp() {
		return Timestamp;
	}



	public void setTimestamp(String timestamp) {
		Timestamp = timestamp;
	}


	
	

	public String transactionToString() {
		return "Transactions [transactionId=" + transactionId + ", amount=" + amount + ", sender=" + sender
				+ ", receiver=" + receiver + ", paymentType=" + paymentType + ", Timestamp=" + Timestamp + "]";
	}
	
    
    
}
