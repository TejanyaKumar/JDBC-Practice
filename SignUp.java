package com.ddl;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.util.JdbcUtil;

public class SignUp {
	  public static void main(String[] args) throws SQLException {
		  
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter user name :");
		  String username = sc.nextLine();
		  
		  System.out.println("Enter password : ");
		  String password = sc.nextLine();
		  
		  JdbcUtil jdbcUtil = new JdbcUtil();
		  Connection connection = jdbcUtil.getConnection();
		  Statement statement = connection.createStatement();
		  
		  String query = "insert into users values ('"+username+"','"+password+"')";
		  
		  statement.executeUpdate(query);
		  System.out.println("Inserted......");
	}

}
