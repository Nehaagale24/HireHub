package com.jobconnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ApplicationDAO {

	public void applyForJob(Application application) {

	    String checkRole = "SELECT role FROM users WHERE user_id = ?";

	    String sql = "INSERT INTO applications "
	            + "(job_id, candidate_id, application_date, status) "
	            + "VALUES (?, ?, ?, ?)";

	    try {
	        Connection con = DBConnection.getConnection();

	        // Step 1: Check user role
	        PreparedStatement checkPs = con.prepareStatement(checkRole);

	        checkPs.setInt(1, application.candidateId);

	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {

	            String role = rs.getString("role");

	            if (!role.equalsIgnoreCase("CANDIDATE")) {

	                System.out.println("Only Candidates Can Apply for Jobs!");

	                rs.close();
	                checkPs.close();
	                con.close();
	                return;
	            }

	        } else {

	            System.out.println("User Not Found!");

	            rs.close();
	            checkPs.close();
	            con.close();
	            return;
	        }

	        rs.close();
	        checkPs.close();

	        // Step 2: Insert job application
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, application.jobId);
	        ps.setInt(2, application.candidateId);
	        ps.setString(3, application.applicationDate);
	        ps.setString(4, application.status);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Job Application Submitted Successfully!");
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void viewMyApplications(int candidateId) {
		
		 String sql = "SELECT a.application_id, a.job_id, "
		            + "j.job_title, j.company_name, j.location, "
		            + "a.application_date, a.status "
		            + "FROM applications a "
		            + "JOIN jobs j ON a.job_id = j.job_id "
		            + "WHERE a.candidate_id = ?";
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, candidateId);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {

			    System.out.println("Application ID: " + rs.getInt("application_id"));
			    System.out.println("Job ID: " + rs.getInt("job_id"));
			    System.out.println("Job Title: " + rs.getString("job_title"));
			    System.out.println("Company: " + rs.getString("company_name"));
			    System.out.println("Location: " + rs.getString("location"));
			    System.out.println("Application Date: " + rs.getDate("application_date"));
			    System.out.println("Status: " + rs.getString("status"));

			    System.out.println("----------------------------");
			}
			
			
		
		}catch(Exception e) {
			e.printStackTrace();
		}
				
		          
		
	}
	
	public void updateApplicationStatus(int applicationId, String status) {
		status = status.trim();

		if (!status.equalsIgnoreCase("PENDING")
		        && !status.equalsIgnoreCase("SHORTLISTED")
		        && !status.equalsIgnoreCase("REJECTED")
		        && !status.equalsIgnoreCase("SELECTED")) {

		    System.out.println("Invalid Application Status!");
		    return;
		}
		
		String sql = "UPDATE applications SET status = ? "
		        + "WHERE application_id = ?";
		
		try {
			Connection con =DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, status);
			ps.setInt(2, applicationId);
			
			int rows= ps.executeUpdate();
			if(rows >0) {
				System.out.println("Application Status Updated Successfully!");
				
			}else {
				System.out.println("Application ID Not Found!");
			}
			
			ps.close();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void viewAllApplications() {
		
		String sql = "SELECT a.application_id, "
				+ "u.name, u.email, "
				+ "j.job_title, j.company_name, "
				+ "a.application_date, a.status "
				+ "FROM applications a "
				+ "JOIN users u ON a.candidate_id = u.user_id "
				+ "JOIN jobs j ON a.job_id = j.job_id";
		try {
		    Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {

		        System.out.println("Application ID: " + rs.getInt("application_id"));
		        System.out.println("Candidate Name: " + rs.getString("name"));
		        System.out.println("Candidate Email: " + rs.getString("email"));
		        System.out.println("Job Title: " + rs.getString("job_title"));
		        System.out.println("Company: " + rs.getString("company_name"));
		        System.out.println("Application Date: " + rs.getDate("application_date"));
		        System.out.println("Status: " + rs.getString("status"));

		        System.out.println("----------------------------");
		        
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
