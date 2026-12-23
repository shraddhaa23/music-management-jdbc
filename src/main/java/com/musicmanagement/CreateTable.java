package com.musicmanagement;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable 
{
	public static void main(String[] args) 
	{
		String query = """
        CREATE TABLE IF NOT EXISTS songs (
            song_id INT AUTO_INCREMENT PRIMARY KEY,
            title VARCHAR(255) NOT NULL,
            release_date DATE,
            duration INT
        );
        """;

		try(Connection connection = DatabaseConnection.getConnection();
            Statement statement = connection.createStatement())
		{
			statement.executeUpdate(query);
			System.out.println("Songs table is ready successfully.");
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
