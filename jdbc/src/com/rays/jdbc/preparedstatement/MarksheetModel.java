package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MarksheetModel {

	public int add(MarksheetBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("insert into marksheet values(?,?,?,?,?,?)");
			
			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getRollNo());
			pstmt.setString(3, bean.getName());
			pstmt.setInt(4, bean.getPhy());
			pstmt.setInt(5, bean.getChm());
			pstmt.setInt(6, bean.getMaths());
			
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
