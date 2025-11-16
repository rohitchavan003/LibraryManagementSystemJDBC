package com.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/blooddb";
    private static final String USERNAME = "root";   // ✅ Added missing 'String'
    private static final String PASSWORD = "root";   // ✅ Added missing 'String'
    
    private static DBUtil instance;

    // Private constructor to prevent direct instantiation
    private DBUtil() {
        super();
    }

    public static DBUtil getInstance() {
		if (instance == null)
            instance = new DBUtil();
        return instance;
		
	}

    // Method to get DB connection
    public Connection getDBConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.err.println(" DBUtility Error: " + e.getMessage());
        }
        return con;
    }

	
}
