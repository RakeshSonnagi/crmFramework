package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.jdbc.Driver;

public class Databaseutility {
	Connection con;
	public void getDbconnection(String url,String username,String password)
	{
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con=DriverManager.getConnection(url, username, password);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void getconnection() throws SQLException
	{
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306");
	}

}
