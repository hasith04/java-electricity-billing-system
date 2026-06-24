package db;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost/ebs";
    private static final String DEFAULT_USER = "root";

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = loadProperties();
        URL = props.getProperty("db.url", DEFAULT_URL);
        USER = props.getProperty("db.user", DEFAULT_USER);
        PASSWORD = props.getProperty("db.password", "");
    }

    private Connection connection;
    public Statement statement;

    public DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            statement = connection.createStatement();
        } catch (Exception e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        Path configPath = Paths.get("db.properties");
        if (!Files.exists(configPath)) {
            System.err.println("Missing db.properties. Copy db.properties.example to db.properties and set your MySQL password.");
            return props;
        }

        try (InputStream in = new FileInputStream(configPath.toFile())) {
            props.load(in);
        } catch (Exception e) {
            System.err.println("Could not read db.properties: " + e.getMessage());
        }
        return props;
    }

    public Connection getConnection() {
        return connection;
    }

    public void close() {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ignored) {}
    }
}
