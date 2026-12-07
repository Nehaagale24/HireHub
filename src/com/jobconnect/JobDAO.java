package com.jobconnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class JobDAO {
	
	public void addJob(Job job) {
		
		String sql= "INSERT INTO jobs" +
		"(recruiter_id, job_title, company_name, location, salary, description)" +
		"VALUES (?, ?, ?, ?,?, ?)";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, job.recruiterId);
			ps.setString(2, job.jobTitle);
			ps.setString(3, job.companyName);
			ps.setString(4, job.location);
			ps.setDouble(5, job.salary);
			ps.setString(6, job.description);
			
			int rows = ps.executeUpdate();
			
			if(rows >0) {
				System.out.println("Job Added Successfully!");
			}
			
			ps.close();
			con.close();
			
		}catch(Exception e){
			System.out.println("Job Addition Failed!");
			e.printStackTrace();
			
			
		}
		
	}
	
	public void viewAllJobs() {
		
		String sql = "SELECT * FROM jobs";
		
		try {
			Connection con = DBConnection.getConnection();
			
			PreparedStatement ps= con.prepareStatement(sql);
			
			ResultSet rs= ps.executeQuery();
			 while(rs.next()) {
				 System.out.println("Job ID:" +rs.getInt("job_id"));
				 System.out.println("Job Title:" +rs.getString("job_title"));
				 System.out.println("Company:" +rs.getString("company_name"));
				 System.out.println("Location:" +rs.getString("location"));
				 System.out.println("Salary" +rs.getDouble("salary"));
				 System.out.println("Description:" +rs.getString("description"));
				 
				 System.out.println("---------------------------------");
				 
			 }
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void searchJobs(String jobTitle) {
		
		String sql = "SELECT * FROM jobs WHERE job_title LIKE ?";
		
		try {
			
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, "%" + jobTitle + "%");
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println("Job ID:" +rs.getInt("job_id"));
				System.out.println("Job Title:" +rs.getString("job_title"));
				System.out.println("Company:" +rs.getString("company_name"));
				System.out.println("Location:" +rs.getString("location"));
				System.out.println("Salary:" +rs.getDouble("salary"));
				System.out.println("Description" +rs.getString("description"));
				System.out.println("----------------------------------");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	public void deleteJob(int jobId, int recruiterId) {
		
		String sql = "DELETE FROM jobs WHERE job_id = ? AND recruiter_id = ?";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, jobId);
			ps.setInt(2, recruiterId);
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("Job Deleted Successfully!");
			}else {
				System.out.println("job ID Not Found!");
			}
			ps.close();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	public void updateJob(int jobId, int recruiterId, String jobTitle,
			String companyName,String location,
			double salary, String description) {
		
		String sql = "UPDATE jobs SET job_title= ?, "
				+ "company_name = ?, "
				+ "location = ?, "
				+ "salary = ?, "
				+ "description = ? "
				+ "WHERE job_id = ? AND recruiter_id = ?";
		
		try{
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, jobTitle);
			ps.setString(2, companyName);
			ps.setString(3, location);
			ps.setDouble(4, salary);
			ps.setString(5, description );
			ps.setInt(6, jobId);
			ps.setInt(7, recruiterId);
			
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("Job Update Successfully!");
			}else {
				System.out.println("Job Id not Found!");
			}
			
			ps.close();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void viewJobById(int jobId) {
		String sql = "SELECT * FROM jobs WHERE job_id = ?";
		
		try {
		    Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(sql);
		    
		    ps.setInt(1, jobId);
		    ResultSet rs = ps.executeQuery();
		    if(rs.next()) {
		    	System.out.println("Job ID: " + rs.getInt("job_id"));
		    	System.out.println("Job Title: " + rs.getString("job_title"));
		    	System.out.println("Company: " + rs.getString("company_name"));
		    	System.out.println("Location: " + rs.getString("location"));
		    	System.out.println("Salary: " + rs.getDouble("salary"));
		    	System.out.println("Description: " + rs.getString("description"));
		    }else {
		    	System.out.println("Job ID Not Found");
		    }
		    rs.close();
		    ps.close();
		    con.close();
		}
		catch (Exception e) {
		    e.printStackTrace();
		}
	}

}
