package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/*
 * Handles JDBC connection with MySQL
 */
public class DBConnection {

    // Database URL
    private static final String URL =
            "jdbc:mysql://localhost:3306/smart_grove";

    // MySQL username
    private static final String USERNAME = "root";

    // MySQL password
    private static final String PASSWORD = "2731101800dD?";

    /*
     * Creates database connection
     */
    public static Connection getConnection() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

            System.out.println("Database Connected!");

        } catch (SQLException e) {

            System.out.println("Connection Failed!");
            e.printStackTrace();
        }

        return connection;
    }
}