/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HomePC
 */
import java.sql.*;

public class LibraryApp {
    public static void main(String[] args) {
        Connection conn = Database.connect();

        if (conn != null) {
            System.out.println("Database connected!");

            try {
                String username = "admin"; // sample login
                String password = "admin123";

                PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?"
                );
                stmt.setString(1, username);
                stmt.setString(2, password);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    System.out.println("Login success! Role: " + rs.getString("role"));
                } else {
                    System.out.println("Login failed!");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

