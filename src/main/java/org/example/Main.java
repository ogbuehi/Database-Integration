package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        readUser();
    }
    public static void createUser(){
        String url = "jdbc:postgresql://localhost:5432/employee_management";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");

        // SQL statement to create a table with columns
        String sql = "CREATE TABLE employees (" +
                "employee_id SERIAL PRIMARY KEY," +
                "name VARCHAR(50) UNIQUE NOT NULL," +
                "email VARCHAR(100) UNIQUE NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ");";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {

            // Execute the SQL statement
            statement.executeUpdate(sql);
            System.out.println("✅ Table 'users' created successfully!");

        } catch (SQLException e) {
            System.err.println("❌ An error occurred while creating the table.");
            e.printStackTrace();
        }
    }
    public static void updateUser(String username, String email){
        String url = "jdbc:postgresql://localhost:5432/employee_management";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");
        String sql = "INSERT INTO users (username, email) VALUES (?, ?)";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            // Set the values for the prepared statement
            pstmt.setString(1, username);
            pstmt.setString(2, email);

            // Execute the insert statement
            int rowsAffected = pstmt.executeUpdate();

            System.out.println("✅ " + rowsAffected + " row(s) inserted successfully!");

        } catch (SQLException e) {
            System.err.println("❌ An error occurred during database operation.");
            e.printStackTrace();
        }

    }
    public static void readUser(){
        String url = "jdbc:postgresql://localhost:5432/employee_management";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");
        String sql = "SELECT user_id, username, email FROM users";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            System.out.println("Users retrieved from the database:");

            // Iterate over the result set
            while (resultSet.next()) {
                int userId = resultSet.getInt("user_id");
                String username = resultSet.getString("username");
                String email = resultSet.getString("email");

                System.out.println("✅ ID: " + userId + ", Username: " + username + ", Email: " + email);
            }

        } catch (SQLException e) {
            System.err.println("❌ An error occurred while retrieving user data.");
            e.printStackTrace();
        }

    }
    public static void deleteUser(){
        String url = "jdbc:postgresql://localhost:5432/employee_management";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");

        // SQL statement to drop the user
        String sql = "DROP USER IF EXISTS myuser";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {

            // Execute the DROP USER statement
            statement.executeUpdate(sql);
            System.out.println("✅ User 'myuser' deleted successfully (if it existed)!");

        } catch (SQLException e) {
            System.err.println("❌ An error occurred while deleting the user.");
            System.err.println("Error Code: " + e.getErrorCode());
            System.err.println("SQL State: " + e.getSQLState());
            e.printStackTrace();
        }
    }

}