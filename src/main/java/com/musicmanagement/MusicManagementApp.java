package com.musicmanagement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MusicManagementApp 
{
    // READ: View all songs
    private static void viewAllSongs() 
	{
        String query = "SELECT * FROM songs ORDER BY song_id";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            boolean hasData = false;

            System.out.println("\n--------------- SONG LIST ---------------");

            while (resultSet.next()) {

                hasData = true;
                System.out.println(
                        resultSet.getInt("song_id") + " | "
                        + resultSet.getString("title") + " | "
                        + resultSet.getDate("release_date") + " | "
                        + resultSet.getInt("duration") + " seconds"
                );
            }

            if (!hasData) {
                System.out.println("No songs available in the database.");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving songs: " + e.getMessage());
        }
    }

    // CREATE: Insert a new song
    private static void addSong(String title, LocalDate releaseDate, int duration) 
	{
        String query = "INSERT INTO songs " + "(title, release_date, duration) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, title);
            preparedStatement.setDate(2, Date.valueOf(releaseDate));
            preparedStatement.setInt(3, duration);

            int rowCount = preparedStatement.executeUpdate();
            System.out.println(rowCount > 0? "Song added successfully.": "Song could not be added.");

        } catch (SQLException e) {
            System.out.println("Error adding song: " + e.getMessage());
        }
    }

    // UPDATE: Update a song title
    private static void updateSong(int songId, String title) 
	{
        String query = "UPDATE songs SET title = ? WHERE song_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, title);
            preparedStatement.setInt(2, songId);

            int rowCount = preparedStatement.executeUpdate();
            System.out.println(rowCount > 0? "Song updated successfully.": "No song updated. Check the song ID.");

        } catch (SQLException e) {
            System.out.println("Error updating song: " + e.getMessage());
        }
    }

    // DELETE: Delete a song
    private static void deleteSong(int songId) 
	{
        String query = "DELETE FROM songs WHERE song_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, songId);

            int rowCount = preparedStatement.executeUpdate();
            System.out.println(rowCount > 0? "Song deleted successfully.": "Song not found with ID: " + songId);

        } catch (SQLException e) {
            System.out.println("Error deleting song: " + e.getMessage());
        }
    }

    // Validate integer input
    private static int readInteger(Scanner scanner, String message) 
	{
        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer.");
            }
        }
    }

    // Validate positive integer input
    private static int readPositiveInteger(Scanner scanner, String message) 
	{
        while (true) {

            int number = readInteger(scanner, message);

            if (number > 0) {
                return number;
            }

            System.out.println("Please enter a number greater than zero.");
        }
    }

    // Validate song title
    private static String readTitle(Scanner scanner) 
	{
        while (true) {

            System.out.print("Enter the song title: ");
            String title = scanner.nextLine().trim();

            if (title.isEmpty()) {
                System.out.println("Song title cannot be empty.");

            } else if (title.length() > 255) {
                System.out.println("Song title cannot exceed 255 characters.");

            } else {
                return title;
            }
        }
    }

    // Validate release date
    private static LocalDate readReleaseDate(Scanner scanner) 
	{
        while (true) {

            System.out.print("Enter the release date (YYYY-MM-DD): ");
            String input = scanner.nextLine().trim();

            try {
                LocalDate date = LocalDate.parse(input);

                if (date.getYear() < 1000 || date.getYear() > 9999) {
                    System.out.println("Enter a year between 1000 and 9999.");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Enter a valid date in YYYY-MM-DD format.");
            }
        }
    }

    // Display application menu
    private static void displayMenu() 
	{
        System.out.println("\n========== MUSIC MANAGEMENT PORTAL ==========");
        System.out.println("1. View all songs");
        System.out.println("2. Add a new song");
        System.out.println("3. Update a song");
        System.out.println("4. Delete a song");
        System.out.println("5. Exit");
        System.out.println("=============================================");
    }

    // Main method
    public static void main(String[] args) 
	{

        System.out.println("Welcome to the Music Management System!");

        try (Scanner scanner = new Scanner(System.in)) 
		{
            boolean running = true;

            while (running) 
			{
                displayMenu();
                int choice = readInteger(scanner, "Enter your choice: ");

                switch (choice) {

                    case 1:
                        viewAllSongs();
                        break;

                    case 2:
                        String title = readTitle(scanner);
                        LocalDate releaseDate = readReleaseDate(scanner);
                        int duration = readPositiveInteger(scanner,"Enter the duration in seconds: ");
                        addSong(title, releaseDate, duration);
                        break;

                    case 3:
                        int updateId = readPositiveInteger(scanner,"Enter the song ID to update: ");
                        String updatedTitle = readTitle(scanner);
                        updateSong(updateId, updatedTitle);
                        break;

                    case 4:
                        int deleteId = readPositiveInteger(scanner,"Enter the song ID to delete: ");
                        deleteSong(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting... Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice! Please select between 1 and 5.");
                }
            }
        }
    }
}
