package com.bankaccount.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import com.bankaccount.model.User;

public class UserDAO {
	private Connection conn;

	public UserDAO(Connection conn) {
		this.conn = conn;
	}
	public boolean validateLogin(User u, String Username, String Password) {
		String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, Username);
			ps.setString(2, Password);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				u.setUserName(rs.getString("username"));
				
				return true;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}
	public void displayDetails(User u, String username) {
		
		try {
			String sql = "SELECT accountno,accounttype,dob,balance FROM users WHERE username = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
	            u.setUserName(username);  
	            u.setAccountNO(rs.getInt("accountno"));
	            u.setAccountType(rs.getString("accounttype"));
	            u.setDob(rs.getDate("dob"));
	            u.setBalance(rs.getInt("balance"));
	        }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	public void getBalance(User u ) {

		try {
			String sql = "SELECT balance FROM users WHERE accountno = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, u.getAccountNO());
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				u.setBalance(rs.getInt("balance"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public boolean credit(User u, int amount) {
		try {
			String sql = "INSERT INTO transactions  (accountno, transactiontype, amount) VALUES(?,?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, u.getAccountNO());
			ps.setString(2, "credit");
			ps.setInt(3, amount);
	
			int updatedBal = u.getBalance()+amount;
			
			if(ps.executeUpdate() == 1) {

				String sqlUpdate = "UPDATE users SET balance = ? WHERE accountno = ?";
				ps = conn.prepareStatement(sqlUpdate);
				ps.setInt(1, updatedBal);
				ps.setInt(2, u.getAccountNO());
				
				if(ps.executeUpdate() == 1) {
					u.setBalance(updatedBal);
					return true;
					
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
		
	}
	
	public String debit(User u, int amount) {
		
		try {
			String sql = "INSERT INTO transactions  (accountno, transactiontype, amount) VALUES(?,?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, u.getAccountNO());
			ps.setString(2,"debit");
			ps.setInt(3, amount);
			int updateBal = u.getBalance() - amount;
			if(updateBal > 0) {
			if(ps.executeUpdate() == 1) {
				String sqlUpdate = "UPDATE users SET balance = ? WHERE accountno = ?";
				ps = conn.prepareStatement(sqlUpdate);
				ps.setInt(1, updateBal);
				ps.setInt(2, u.getAccountNO());
				if(ps.executeUpdate() == 1) {
					u.setBalance(updateBal);
					return "TRUE";
				}
				else {
					return "FALSE";
				}
				
			}
			else {
				return "Low balance";
			}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return "Failed";
		
	}
	public ResultSet getTransaction(User u) {
		try {
			String sql = "SELECT transactiontype, amount, transaction_date FROM transactions WHERE accountno = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, u.getAccountNO());
			ResultSet rs = ps.executeQuery();
			return rs;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
	
	public boolean addUser(User u){
		try {
		String sql = "INSERT INTO users (username, password, accounttype, dob, balance) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1, u.getUserName());
		ps.setString(2, u.getPassword());
		ps.setString(3, u.getAccountType());
		ps.setDate(4, u.getDob());
		ps.setInt(5, u.getBalance());
		if(ps.executeUpdate()==1) {
			return true;
		}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	

}
