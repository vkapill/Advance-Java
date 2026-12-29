package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class WaterTankModel {

	public int add(WaterTankBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			//class loader 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			//create statement
			PreparedStatement pstmt = conn.prepareStatement("insert into water_tank values(?,?,?,?,?,?)");
			
			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getTankCode());
			pstmt.setString(3, bean.getLocation());
			pstmt.setInt(4, bean.getCapacityLiters());
			pstmt.setInt(5, bean.getCurrentLevel());
			pstmt.setDate(6, bean.getLastCleaningDate());
			
			int i = pstmt.executeUpdate();
			
			conn.commit();
			
			System.out.println("update successfull rows affected: "+i);
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			conn.rollback();
			
		} finally {
			
			conn.close();
			
		}
		
		return bean.getId();
		
	}

	
	public int delete(WaterTankBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("delete from water_tank where id = ?");
			
			pstmt.setInt(1, bean.getId());
			
			int i = pstmt.executeUpdate();
			
			conn.commit();
			System.out.println("rows Affected: "+i);
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			conn.rollback();
			
		} finally {
			
			conn.close();
			
		}
		
		return bean.getId();
		
	}

	
    public int update(WaterTankBean bean) throws Exception {
		
		Connection conn = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			conn.setAutoCommit(false);
			
			PreparedStatement pstmt = conn.prepareStatement("update water_tank set location = ? where id = ?");
			
			pstmt.setString(1, bean.getLocation());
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

    public WaterTankBean findByPk(int id) throws Exception {
    	

		Connection conn = null;
		WaterTankBean bean = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			PreparedStatement pstmt = conn.prepareStatement("select * from water_tank where id = ?");
    	
			pstmt.setInt(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				
			bean = new WaterTankBean();
			
			bean.setId(rs.getInt("id"));
			bean.setTankCode(rs.getString("tankCode"));
			bean.setLocation(rs.getString("location"));
			bean.setCapacityLiters(rs.getInt("capacityLiters"));
			bean.setCurrentLevel(rs.getInt("currentLevel"));
			bean.setLastCleaningDate(rs.getDate("lastCleaningDate"));
				
			}
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			
		} finally {
			
			conn.close();
			
		}
		return bean;
    }
}
