
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Local MySQL server
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/traceback";

    // Read credentials from environment variables
    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    // Private constructor: prevent object creation
    private DatabaseConnection() {
    }

    // Establish database connection
    public static Connection getConnection() throws SQLException {

        if (USER == null || USER.isBlank()) {
            throw new IllegalStateException(
                    "DB_USER environment variable is missing."
            );
        }

        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new IllegalStateException(
                    "DB_PASSWORD environment variable is missing."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
