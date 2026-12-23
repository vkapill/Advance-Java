package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RepairRequestModule {

	public static void main(String[] args) throws Exception {

		// class loader
		Class.forName("com.mysql.cj.jdbc.Driver");

		// make connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		// Create statement to run queries
		Statement stmt = conn.createStatement();

		//stmt.executeUpdate(
//				"create table RepairRequestModule(id int primary key,deviceName varchar(100),deviceBrand varchar(50), problemDescription varchar(255),repairCost int,repairStatus varchar(30))");

//		int i = stmt.executeUpdate("INSERT INTO repairrequestmodule VALUES (1, 'Laptop', 'HP', 'Screen not working', 3500, 'Completed'), (2, 'Mobile', 'Samsung', 'Battery draining quickly', 1200, 'Pending'), (3, 'Laptop', 'Dell', 'Keyboard not working', 1800, 'In Progress'), (4, 'Mobile', 'Apple', 'Display broken', 8500, 'Completed'), (5, 'Tablet', 'Lenovo', 'Charging port damaged', 1500, 'Pending')");
//		
//		System.out.println("rows affected: "+i);
		
		int i = stmt.executeUpdate("update repairrequestmodule set date =  case id when 1 then '2026-12-22' when 2 then '2026-11-22' when 3 then '2026-10-22' when 4 then '2026-12-22' when 5 then '2026-12-29' end WHERE id IN (1, 2, 3, 4, 5);" );
		
		ResultSet rs = stmt.executeQuery("select * from repairrequestmodule");
		
		
		while(rs.next()) {
			
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("deviceName"));
			System.out.println(rs.getString("deviceBrand"));
			System.out.println(rs.getString("problemDescription"));
			System.out.println(rs.getInt("repairCost"));
			System.out.println(rs.getString("repairStatus"));
			System.out.println(rs.getDate("date"));
			System.out.println("---------------------------");
		   
			
		}
		
	}

}
