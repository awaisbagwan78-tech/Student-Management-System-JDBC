package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static final String URL = "jdbc:mysql://localhost:3306/studentmanagement";
	private static final String USER = "root";
	private static final String PASSWORD = "AWAIS@05";
	
	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(URL,USER,PASSWORD);
		} catch (SQLException e) {
			
			System.out.println("DBConnection class me error hai.");
			e.printStackTrace();
			return null;
		}
	}
}
