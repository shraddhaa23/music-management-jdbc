package project;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreatingDatabase 
{
	public static void main(String[] args) 
	{	
		String query = "CREATE DATABASE IF NOT EXISTS music_app";


		try (Connection connection = DatabaseConnection.getServerConnection();
            Statement statement = connection.createStatement()) 
		{
			statement.executeUpdate(query);
            System.out.println("Database is ready successfully.");
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
