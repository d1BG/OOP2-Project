package bg.tu_varna.sit.oop2project.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:h2:./data/developersdb";
    private static final String USER = "CourierCompanies";
    private static final String PASSWORD = "CourierCompanies123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}