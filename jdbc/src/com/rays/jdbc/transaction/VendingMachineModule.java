package com.rays.jdbc.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class VendingMachineModule {

	public static void main(String[] args) throws Exception {
		
//		Connection conn = null;
		
		

		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
		
		//make connection
//		conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
		
//		conn.setAutoCommit(false);
		
		//create statement to run queries
		Statement stmt = conn.createStatement();
		
		
		ResultSet rs = stmt.executeQuery("select * from vending_machine_module where machineStatus = 'active'");
		
		while(rs.next()) {
			
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("machineCode"));
			System.out.println(rs.getString("machineLocation"));
			System.out.println(rs.getInt("totalSlots"));
			System.out.println(rs.getInt("availableProducts"));
			System.out.println(rs.getString("machineStatus"));
			System.out.println("----------------------");
			
		}
		
		
//		try {
			
			
			
			//loader class
//			
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			
//			//make connection
//			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
//			
//			conn.setAutoCommit(false);
//			
//			//create statement to run queries
//			Statement stmt = conn.createStatement();
			
//			stmt.executeUpdate("create table vending_machine_module(id int primary key, machineCode varchar(45), machineLocation varchar(45), totalSlots int, availableProducts int, machineStatus varchar(45))");
//			
//			System.out.println("Table Created Successfully");
			
//			int i = stmt.executeUpdate("insert into vending_machine_module values(1, '1101','indore', 40, 35, 'active'),"
//					+ "( 2, '1102', 'mumbai', 51, 40,'active'),"
//					+ "( 3, '1103', 'kolkata', 39, 39,'abaodoned'),"
//					+ "( 4, '1104', 'jamnagar', 40, 35,'active')");
//			
//			System.out.println("insert complete. rows affected: "+i);
			
			
//			
//			conn.commit();
//			
//		} catch (Exception e) {
//			
//			System.out.println(e.getMessage());
//			
//			conn.rollback();
//			
//		} finally {
//			
//			conn.close();
//			
//		}
		
	}
	
}
