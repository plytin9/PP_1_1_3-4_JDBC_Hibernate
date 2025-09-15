package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    private static final String URL = "jdbc:mysql://localhost:3306/vlad";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Vladstav9!";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Загружаем драйвер (можно не писать с JDBC 4.0+, но часто добавляют)
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }
}