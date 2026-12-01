package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Central JDBC configuration. Update USER and PASSWORD before running. */
public final class DBConnection {
  private static final String URL = "jdbc:mysql://localhost:3306/campus_event_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";  
    private static final String USER = "root";
    private static final String PASSWORD = "sql@123";

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found. Add the Connector/J JAR from lib to your classpath.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
