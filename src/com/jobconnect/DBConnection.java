package com.jobconnect;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	public static Connection getConnection() {
		
		Connection con =null;
		try {
			String url="jdbc:mysql://localhost:3306/jobconnect_db";
			String username="root";
			String password = System.getenv("DB_PASSWORD");
			
			 if (password == null || password.isEmpty()) {
			        throw new RuntimeException("DB_PASSWORD environment variable is not set!");
			    }
			
			con =DriverManager.getConnection(url, username, password);
			System.out.println("Database Connection Successfully!!");
			
		}catch(Exception e) {
			System.out.println("Database Connection Failed!");
			e.printStackTrace();
		}
		
		return con;
	}

}
