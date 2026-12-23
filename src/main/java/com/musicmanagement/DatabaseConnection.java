package com.musicmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection 
{
	private static final String SERVER_URL ="jdbc:mysql://localhost:3306/";
	private static final String DATABASE_URL = SERVER_URL + "music_app";
	private static final String USERNAME = System.getenv("DB_USERNAME");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");
	
	public static Connection getServerConnection() throws SQLException {
		return DriverManager.getConnection(SERVER_URL, USERNAME, PASSWORD);
	}
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
	}
}