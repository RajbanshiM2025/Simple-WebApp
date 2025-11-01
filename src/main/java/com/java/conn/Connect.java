package com.java.conn;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {
 
	public static Connection getConn() throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn =DriverManager.getConnection("jdbc:mysql://localhost/webapp", "root", "");
		return conn;
		
	}
	
}
