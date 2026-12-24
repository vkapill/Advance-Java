package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MarksheetModel {

	public int add(MarksheetBean bean) throws Exception {
		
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
	
}
