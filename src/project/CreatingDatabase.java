package project;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreatingDatabase 
{
	public static void main(String[] args) 
	{	
		String query = "CREATE DATABASE IF NOT EXISTS music_app";

		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			Statement statement = connection.createStatement();
			int rowCount = statement.executeUpdate(query);
			System.out.println(rowCount==1? "Database is created successfully" : "Database is not created");
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
