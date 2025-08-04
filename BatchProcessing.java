package com.batch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.util.JdbcUtil;

public class BatchProcessing {
      public static void main(String[] args) throws SQLException {
    	  JdbcUtil jdbcUtil = new JdbcUtil();
  		Connection connection = jdbcUtil.getConnection();
  		connection = jdbcUtil.getConnection();
  		
  		PreparedStatement statement = connection.prepareStatement("insert into employees values(?,?,?)");
  		
  		statement.setInt(1, 400);
  		statement.setString(2, "raghav.iyer@company.com");
  		statement.setDouble(3, 15000);
  		
  		statement.addBatch();
  		
  		statement.setInt(1, 500);
  		statement.setString(2, "arnab.mukraji@company.com");
  		statement.setDouble(3, 20000);
  		
  		statement.addBatch();
  		
  		statement.executeBatch();
  		
  		System.out.println("Added Batch..........");
  		
	}
}
