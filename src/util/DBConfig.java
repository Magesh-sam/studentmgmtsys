package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConfig {
    private static final String PROPS_FILE = "src/env.properties";

    private static Connection conn;

    private DBConfig() {

    }

    public static Connection getConnection() {
        if (conn == null) {
            try (InputStream input = new FileInputStream(PROPS_FILE)) {
                Properties prop = new Properties();
                prop.load(input);
                String url = prop.getProperty("db.url");
                String username = prop.getProperty("db.username");
                String password = prop.getProperty("db.password");
                conn = DriverManager.getConnection(url, username, password);
                System.out.println("Database Connection Established!");
            } catch (IOException e) {
                System.err.println("Failed to load the properties file.");
                e.printStackTrace();
            } catch (SQLException e) {
                System.err.println("Connection Failed! Check database URL, username, or password.");
                e.printStackTrace();
            }
        }
        return conn;
    }

}
