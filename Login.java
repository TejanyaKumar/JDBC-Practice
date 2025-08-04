package com.ddl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.util.JdbcUtil;

public class Login {
	
	 public static void main(String[] args) throws SQLException {
		  
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter user name :");
		  String username = sc.nextLine();
		  
		  System.out.println("Enter password : ");
		  String password = sc.nextLine();
		  
		  JdbcUtil jdbcUtil = new JdbcUtil();
		  Connection connection = jdbcUtil.getConnection();
		  Statement statement = connection.createStatement();
		  
		 String query = "select * from users where username = '"+username+"'"
		 		+ " and password = '"+password+"'";
		 
		 ResultSet resultSet = statement.executeQuery(query);
		 
		 if(resultSet.next()) {
			 System.out.println("Logged in....");
		 }else {
			 System.out.println("Invalid Credentials");
		 }
	}


}
