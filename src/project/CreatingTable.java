package project;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreatingTable 
{

	public static void main(String[] args) 
	{
		String query1 = "USE music_app";
		String query2 = "CREATE TABLE songs ("
				+ "song_id INT AUTO_INCREMENT PRIMARY KEY,"
				+ "title VARCHAR(255) NOT NULL,"
				+ "release_date DATE,"
				+ "duration INT"
				+ ");";
		
		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			Statement statement = connection.createStatement();
			statement.execute(query1);
			int rowCount = statement.executeUpdate(query2);
			System.out.println(rowCount==0? "Table is created succesfully" : "Table is not created");
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
