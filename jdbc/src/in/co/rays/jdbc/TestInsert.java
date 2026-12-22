package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	
	public static void main(String[] args) throws Exception{
		
		//class loader
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//make connection to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
		
		System.out.println("connection successful: "+ conn.getCatalog());
		
		//make statement 
		Statement stmt = conn.createStatement();
		
		int i = stmt.executeUpdate("insert into st_user values(2,'mahan','lal','user','mahan123','2002-02-21')");
		
		System.out.println("record insertes row affected: " + i);

		
	}
	
}
