package com.bank;
import java.sql.*;
import java.util.Scanner;

public class Account {
 
	 Connection con;
	 
	 
	 
     //Account creation Logic
	public void AccountCreation(String username, String password) throws Exception{
		con = DatabaseConnection.DbConnection();
		String query = "INSERT INTO accounts(username, password, balance) VALUES (?, ?, ?)";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1,username);
		ps.setString(2,password);
		ps.setDouble(3, 0.00);
		ps.executeUpdate();
		System.out.println("Account Created Successfully!!!!..................");
	}
	
	
	
	
	//Login logic 
	public boolean Login(String username, String password) throws Exception {
		con = DatabaseConnection.DbConnection();
		String query = "Select * from accounts where username=? AND password=?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, username);
		ps.setString(2, password);

		ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			System.out.println("Login Succesfull..........");
			return true;
		}
		else {
			System.out.println("Invalid Username or Password.........");
			return false;
		}	
	}
	
	
	
	
	//Withdraw Money method
	public void debit(String username, double Amount) throws Exception {
    	con = DatabaseConnection.DbConnection();
    	//Scanner sc = new Scanner(System.in);
    	String query = "Select balance from accounts where username = ?";
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setString(1, username);
    	ResultSet rs = ps.executeQuery();
    	rs.next();
    	double bal = rs.getDouble("balance");
    	if(bal < Amount) {
    		System.out.println("Insufficient Balance...");
    	}
    	else {
    		double newbal = bal - Amount;
    		String query2 = "Update accounts Set balance = ? where username = ?";
    		PreparedStatement ps2 = con.prepareStatement(query2);
    		ps2.setDouble(1, newbal);
    		ps2.setString(2, username);
    		ps2.executeUpdate();
    		System.out.println("Amount debited : "+Amount);
    		System.out.println("Available Balance : "+newbal);
    	}
    }
	
	
	
	
	//Deposit Money method
	public void credit(String username, double amount) throws Exception{
    	con = DatabaseConnection.DbConnection();
    	String query = "Select balance from accounts where username = ?";
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setString(1, username);
    	ResultSet rs = ps.executeQuery();
    	rs.next();
		double bal = rs.getDouble("balance");
		Double newbal = (bal)+(amount);
		String query1 = "Update accounts Set balance = ? where username = ?";
		PreparedStatement ps2 = con.prepareStatement(query1);
		ps2.setDouble(1, newbal);
		ps2.setString(2, username);
		ps2.executeUpdate();
		System.out.println("Amount Credited : "+amount);
		System.out.println("Available Balance : "+newbal);
     }
	
	
	//Display bank balance method
	public void display(String username) throws Exception {
		con = DatabaseConnection.DbConnection();
		String query = "SELECT balance FROM accounts WHERE username = ?";
		PreparedStatement ps =con.prepareStatement(query);
		ps.setString(1, username);
		ResultSet rs = ps.executeQuery();
		
		rs.next();
		double bal = rs.getDouble("balance");
		System.out.printf("Balance available: %.2f%n", bal);
	}
	
	 //Account deletion Logic
		public void DeleteAccount(String username) throws Exception{
			con = DatabaseConnection.DbConnection();
			Scanner sc = new Scanner(System.in);
			System.out.print("Are you sure you want to delete this account?(YES/NO) : ");
			String ans = sc.nextLine();
			
			if(!ans.equals("YES")) {
				System.out.println("Account deletion cancelled...");
				return;
			}
			
			System.out.print("Enter your Password to delete the account : ");
			String pass = sc.nextLine();
			String query1 = "SELECT password FROM accounts WHERE username = ?";
			PreparedStatement ps1 = con.prepareStatement(query1);
			ps1.setString(1,username);
			ResultSet rs = ps1.executeQuery();
			
			if(rs.next()) {
				String correct = rs.getString("password");
				
				if(pass.length() != correct.length()) {
					System.out.println("Password did not match");
				}
				else {
					String query2 = "DELETE FROM accounts WHERE username = ?";
					PreparedStatement ps2 = con.prepareStatement(query2);
					ps2.setString(1,username);
					ps2.executeUpdate();
					System.out.println("Your Account has been deleted !!!!!!");
				}
			}
			else {
				System.out.println("Account not found....");
			}

		}
}
