package buivan.pttk.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAO {
//    private static final String URL = "jdbc:mysql://localhost:3306/RestManDB";
private static final String URL = "jdbc:mysql://localhost:3306/restman_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234567890";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return conn;
    }
}

