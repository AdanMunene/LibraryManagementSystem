/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HomePC
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/librarydb", "root", "" // adjust if your MySQL has a password
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

