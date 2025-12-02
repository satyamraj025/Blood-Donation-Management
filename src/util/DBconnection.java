/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

/**
 *
 * @author DELL
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

    private static final String URL = "jdbc:mysql://localhost:3306/bloodbank";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // or your password

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        // Load MySQL Driver (MySQL 8+)
        Class.forName("com.mysql.jdbc.Driver");
        // Get connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

