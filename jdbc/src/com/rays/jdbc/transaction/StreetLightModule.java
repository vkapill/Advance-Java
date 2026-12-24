package com.rays.jdbc.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StreetLightModule {

	public static void main(String[] args) throws Exception {
		
		Connection conn = null;
		
		try {
			
			
			//class loader
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			
			//Create statement
			Statement stmt = conn.createStatement();
			
			stmt.executeUpdate("insert into street_light values(1, 1011, 'dalalStreet', 12, '2026-12-22', 'active'),"
					+ "(2, 1012, 'mainAb', 21, '2026-12-22', 'active'),"
					+ "(3, 1022, 'rbc', 15, '2026-12-23', 'inActive'),"
					+ "(4, 1031, 'bc', 16, '2026-12-24', 'active')");
			
			conn.commit();
			System.out.println("query succesfull");
			
			} catch (Exception e) {
				
				System.out.println(e.getMessage());
				
			} finally {
				
				conn.close();
				
			}
		
	}
	
}
