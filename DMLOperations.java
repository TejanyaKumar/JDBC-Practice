package com.dml;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DMLOperations {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//Register the Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver Registered");
        
        
        // Establish Connection
        String url ="jdbc:mysql://localhost:3306/flm_adv_java";
        String userName="root";
        String password="Teja@2001";
        
        Connection connection = DriverManager.getConnection(url, userName, password);
        
        //Create Statement
        Statement statement = connection.createStatement();
        
        //Prepare Query
       // String query2 = "update employees set salary=40000 where empid=300";
        
        String query3 = "delete from employees where empid=400";
        
        statement.executeUpdate(query3);
        
        System.out.println("Deleted Data........");
	}

}

