package com.bankaccount.model;

import java.sql.Date;

public class User {
	private int AccountNO;
	private String UserName;
	private String Name;
	private String AccountType;
	private Date dob;
	private int Balance;
	private String password;
	
	public User() {
		
	}
	
	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public int getAccountNO() {
		return AccountNO;
	}
	public void setAccountNO(int accountNO) {
		AccountNO = accountNO;
	}
	public String getUserName() {
		return UserName;
	}
	public void setUserName(String userName) {
		UserName = userName;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getAccountType() {
		return AccountType;
	}
	public void setAccountType(String accountType) {
		AccountType = accountType;
	}
	public int getBalance() {
	
		return Balance;
	}
	public void setBalance(int balance) {
		Balance = balance;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword( String Password) {
		Password = password;
	}

}

