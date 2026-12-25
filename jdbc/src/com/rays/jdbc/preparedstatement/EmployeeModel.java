package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeModel {

	public int add(EmployeeBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			//class loader
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			
			conn.setAutoCommit(false);
			//prepared statement
			PreparedStatement pstmt = conn.prepareStatement("insert into employee values(?,?,?,?,?)");
			
			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getCompany());
			pstmt.setInt(4, bean.getSalary());
			pstmt.setInt(5, bean.getDept_id());
			
			int i = pstmt.executeUpdate();
			conn.commit();
			
			System.out.println("query successfull rows affected: "+i);
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			conn.rollback();
			
		} finally {
			
			conn.close();
			
		}
		
		return bean.getId();
		
		
		
	}
	
	public int update(EmployeeBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("update employee set salary = ? where id = ?");
			
			pstmt.setInt(1, bean.getSalary());
			pstmt.setInt(2, bean.getId());
			
			
			int i = pstmt.executeUpdate();
			
			conn.commit();
			
			System.out.println("Update successfull rows affected: "+i);
			
			
			
		} catch (Exception e) {

                System.out.println(e.getMessage());
                conn.rollback();
			
		} finally {
			
			conn.close();
			
		}
		
		return bean.getId();
		
	}
}
