package com.matadata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import com.util.JdbcUtil;

public class MetaDataInfo {
	public static void main(String[] args) throws SQLException {
		JdbcUtil jdbcUtil = new JdbcUtil();
		Connection connection =jdbcUtil.getConnection();
		
		String query = "Select * from Employees";
		PreparedStatement statement = connection.prepareStatement(query);
		
		ResultSet resultSet = statement.executeQuery();
		ResultSetMetaData metaData = resultSet.getMetaData();
		
		System.out.println("Column Count " + metaData.getColumnCount());
		System.out.println(metaData.getColumnName(1)+"\t"+
		metaData.getColumnName(2)+"\t"+ "   "+metaData.getColumnName(3));
		while(resultSet.next()) {
           System.out.println(resultSet.getInt(1)+"\t"+resultSet.getString(2)+
        		   "\t"+resultSet.getDouble(3));
		}
		
	}

}
