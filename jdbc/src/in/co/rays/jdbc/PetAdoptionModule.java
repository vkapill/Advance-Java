package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PetAdoptionModule {

	public static void main(String[] args) throws Exception {
		
		//class loader
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//make connection 
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays","root","root");
		
		//make statement to run queries
		
		Statement stmt = conn.createStatement();
		
//		stmt.executeUpdate("create table PetAdoptionModule(id int primary key,petName varchar(45), petType varchar(45), breed varchar(45), age int, adoptionStatus varchar(45))");
		
//		int i = stmt.executeUpdate("insert into petadoptionmodule values(1, 'tom','cat','gundog',5,'adopted'),(2, 'cherry','dog','black',5,'adopted'),(3, 'max','cat','sporty',9,'not adoptet')");
		
//		System.out.println("rows affected: ");
		
		ResultSet rs = stmt.executeQuery("select * from petadoptionmodule");
		
		System.out.println(rs);
		
		while (rs.next()) {
		
		System.out.println(rs.getInt("id"));
		System.out.println(rs.getString("petName"));
		System.out.println(rs.getString("petType"));
		System.out.println(rs.getString("login"));
		System.out.println(rs.getString("password"));
		System.out.println(rs.getDate("dob"));
		System.out.println("----------");
		}
	}
}
