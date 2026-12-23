package project;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CRUD_Operations {

	private static void readData() 
	{
		String query1 = "SELECT * FROM songs";
		boolean hasData = false;
		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query1);
			while (resultSet.next()) 
			{
				hasData = true;
				System.out.println(resultSet.getInt("song_id") + " | " + resultSet.getString("title") + " | "
						+ resultSet.getDate("release_date") + " | " + resultSet.getInt("duration"));
			}
			if (!hasData) 
			{
				System.out.println("No data available in the database.");
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

	private static void insertData(String new_title, String new_release_date, int new_duration) 
	{
		String query1 = "INSERT INTO songs(title,release_date,duration) VALUES (?,?,?)";

		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(query1);
			preparedStatement.setString(1, new_title);
			Date date = Date.valueOf(new_release_date);
			preparedStatement.setDate(2, date);
			preparedStatement.setInt(3, new_duration);
			int rowCount = preparedStatement.executeUpdate();
			System.out.println(rowCount >= 1 ? "The record is inserted successfully" : "The record is not inserted");

		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static void updateData(int id, String title) 
	{
		String query1 = "UPDATE songs SET title = ? WHERE song_id = ?";

		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(query1);
			preparedStatement.setString(1, title);
			preparedStatement.setInt(2, id);
			int rowCount = preparedStatement.executeUpdate();
			System.out.println(rowCount > 0 ? "The record is updated successfully" : "The record is not updated");
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

	private static void deleteData(int id) 
	{
		String query1 = "DELETE FROM songs WHERE song_id = ?";

		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(query1);
			preparedStatement.setInt(1, id);
			int rowCount = preparedStatement.executeUpdate();
			System.out.println(rowCount > 0 ? "The record is deleted successfully" : "The record is not deleted");
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		System.out.println("------WELCOME TO THE MUSIC PORTAL--------");
		Scanner scanner = new Scanner(System.in);
		boolean loop = true;
		while (loop) 
		{
			System.out.println("\nWhich operation do you want to perform?");
			System.out.println("PRESS 1 - View all songs");
			System.out.println("PRESS 2 - Insert a new song");
			System.out.println("PRESS 3 - Update a song");
			System.out.println("PRESS 4 - Delete a song");
			System.out.println("PRESS 5 - Exit");
			System.out.print("Enter choice: ");
			int choice = 0;
			try 
			{
				choice = scanner.nextInt();
			} 
			catch (InputMismatchException e) 
			{
				System.out.println("Invalid input! Please enter a number between 1 and 5.");
				continue;
			}
			
			switch (choice) 
			{
			case 1:
				CRUD_Operations.readData();
				break;

			case 2:
				System.out.println("Enter the title of the song: ");
				scanner.nextLine();
				String new_title = scanner.nextLine();

				System.out.println("Enter the release date of the song (YYYY-MM-DD): ");
				String new_release_date = scanner.nextLine();

				System.out.println("Enter the duration of the song (in seconds): ");
				int new_duration = scanner.nextInt();

				CRUD_Operations.insertData(new_title, new_release_date, new_duration);
				break;

			case 3:
				System.out.println("Enter the id of the song: ");
				int id = scanner.nextInt();
				scanner.nextLine();

				System.out.println("Enter the title of the song: ");
				String update_title = scanner.nextLine();

				CRUD_Operations.updateData(id, update_title);
				break;

			case 4:
				System.out.println("Enter the id of the song: ");
				int song_id = scanner.nextInt();
				scanner.nextLine();

				CRUD_Operations.deleteData(song_id);
				break;
			
			case 5:
				System.out.print("Exiting... Goodbye!");
                scanner.close();
                loop = false;
                break;

			default:
				System.out.print("Invalid Input Entered!");
				break;
			}
		}
	}
}
