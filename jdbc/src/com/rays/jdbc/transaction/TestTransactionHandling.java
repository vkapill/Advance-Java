package com.rays.jdbc.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestTransactionHandling {

	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate(
					"insert into st_user values(3, 'Daksh', 'daksh123', '2005-05-05', 'mehra', 'logged-out')"); // SQL1
			i = stmt.executeUpdate(
					"insert into st_user values(4, 'Karan', 'karan123', '2005-05-05','arora', 'logged')"); // SQL2
			i = stmt.executeUpdate(
					"insert into st_user values(4, 'Ramesh', 'ramesh123', '2005-05-05', 'kumar', 'logged')"); // SQL3

			conn.commit();
			System.out.println("Records Inserted Successfully");

		} catch (Exception e) {

			System.out.println(e.getMessage());
			conn.rollback();

		} finally {
			conn.close();
		}

	}

}
