package com.goit.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final Database INSTANCE = new Database();
    private Connection connection;

    private Database() {
        try {
            // Updated JDBC URL to specify the database location, maybe memory or file. Let's use a file for persistence.
            // Using H2 local file db in the project directory
            connection = DriverManager.getConnection("jdbc:h2:./testdb");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Database getInstance() {
        return INSTANCE;
    }

    public Connection getConnection() {
        return connection;
    }
}
