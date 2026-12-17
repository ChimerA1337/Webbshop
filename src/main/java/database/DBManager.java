package database;

import java.io.IOException;
import java.sql.*;

public class DBManager {
    private static final String URL = System.getenv("WEBSHOP_DB_URL");
    private static final String USERNAME = System.getenv("WEBSHOP_DB_USERNAME");
    private static final String PASSWORD = System.getenv("WEBSHOP_DB_PASSWORD");

    private Connection dbConnection;

    private static void requireConfig() {
        if (URL == null || USERNAME == null || PASSWORD == null) {
            throw new IllegalStateException(
                "Database is not configured. Set WEBSHOP_DB_URL, WEBSHOP_DB_USERNAME and WEBSHOP_DB_PASSWORD environment variables.");
        }
    }

    public boolean connect() throws SQLException {
        requireConfig();
        try {
            Class.forName("org.postgresql.Driver");
            dbConnection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        catch(ClassNotFoundException exception) {
            System.out.println("Can't connect for some reason: " + dbConnection + exception.getMessage());
            return false;
        }
        return true;
    }

    public void disconnect() throws IOException, SQLException {
        dbConnection.close();
    }

    public static Connection openConnection() throws SQLException {
        requireConfig();
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public Connection getConnection() {
        return dbConnection;
    }
}
