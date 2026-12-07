package com.jobconnect;
import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.PreparedStatement;
public class UserDAO {
	
	public void registerUser(User user) {
		String sql = "INSERT INTO users (name, email, password, role) VALUES(?,?,?,?)";
		
		try {
			
			Connection con = DBConnection.getConnection();
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, user.name);
			ps.setString(2, user.email);
			ps.setString(3, user.password);
			ps.setString(4, user.role);
			
			int rows= ps.executeUpdate();
			
			if(rows > 0) {
				System.out.println("User Registered Successfully!");
			}else {
			    System.out.println("Registration Failed!");
			}
			
			ps.close();
			con.close();
			
		}catch(Exception e) {
			System.out.println("Registration Failed!");
			e.printStackTrace();
		}
	}
	
	public User loginUser(String email, String password) {

	    String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, email);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            User user = new User();

	            user.userId = rs.getInt("user_id");
	            user.name = rs.getString("name");
	            user.email = rs.getString("email");
	            user.role = rs.getString("role");

	            System.out.println("Login Successful!!");
	            System.out.println("Welcome, " + user.name);
	            System.out.println("Your Role: " + user.role);

	            rs.close();
	            ps.close();
	            con.close();

	            return user;

	        } else {

	            System.out.println("Invalid Email or Password");

	            rs.close();
	            ps.close();
	            con.close();

	            return null;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

}
