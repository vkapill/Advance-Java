package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {

	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//make connection to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
		
		System.out.println("connection successful: "+ conn.getCatalog());
		
		//make statement 
		Statement stmt = conn.createStatement();
		
		
		int i = stmt.executeUpdate("update st_user set firstt_name = 'vaman' where id = 1");
		
		System.out.println("row affected: "+i);
		
	}
	
}
