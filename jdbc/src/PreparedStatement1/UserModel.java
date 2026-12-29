package PreparedStatement1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserModel {

	public UserBean findByPk(int id) throws Exception {
		
		Connection conn = null;
		UserBean bean = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			//make statement
			PreparedStatement pstmt = conn.prepareStatement("select * from st_user where id = ?");
			
			pstmt.setInt(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
			
			bean = new UserBean();
				
			bean.setId(rs.getInt("id"));
			bean.setFirsttName(rs.getString("firstt_Name"));
			bean.setPassword(rs.getString("password"));
			bean.setDob(rs.getDate("dob"));
			bean.setLastName(rs.getString("last_name"));
			bean.setLogin(rs.getString("login"));
			
			
		    }
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
			conn.rollback();
			
		} finally {
			
			conn.close();
			}
		return bean;
		
	}
	
	public UserBean authenticate(String login , String password) throws Exception {
		
		Connection conn = null;
		UserBean bean = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			
			PreparedStatement pstmt = conn.prepareStatement("select * from st_user where login = ? and password = ?");
		    
			pstmt.setString(1, login);
			pstmt.setString(2, password);
			
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
			
			bean = new UserBean();
				
			bean.setId(rs.getInt("id"));
			bean.setFirsttName(rs.getString("firstt_Name"));
			bean.setPassword(rs.getString("password"));
			bean.setDob(rs.getDate("dob"));
			bean.setLastName(rs.getString("last_name"));
			bean.setLogin(rs.getString("login"));
			
			}} catch (Exception e) {
				
				System.out.println(e.getMessage());
				conn.rollback();
				
			} finally {
				
				conn.close();
				
			}
			
			return bean;
			
	}
	
}
