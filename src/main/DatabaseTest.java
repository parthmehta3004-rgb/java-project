
package main;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println("MySQL Connected Successfully!");
            System.out.println("Database Name: " + connection.getCatalog());

        } catch (SQLException | IllegalStateException e) {

            System.out.println("Connection Failed!");
            System.out.println(e.getMessage());
        }
    }
}
