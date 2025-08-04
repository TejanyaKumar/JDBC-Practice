package com.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.util.JdbcUtil;

public class StoredProcedures {
	
	public static void main(String[] args) throws SQLException {
		JdbcUtil jdbcUtil = new JdbcUtil();
		Connection connection = jdbcUtil.getConnection();
		CallableStatement statement = connection.prepareCall("{call getallemployees}");
		 
		ResultSet result = statement.executeQuery();
		
		while(result.next()) {
			System.out.println(result.getInt(1)+"\t"+ result.getString(2)+"\t\t"+
		result.getDouble(3));
		}
	}
	
	

}
