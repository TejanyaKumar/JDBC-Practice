package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcUtil {
	
	Connection connection = null;
	
	public Connection getConnection() throws SQLException {
	
	 
     if(connection == null) { 
      connection = DriverManager.getConnection(Constants.URL,Constants.userName,Constants.password);
     }
     return connection; 
	}

}
