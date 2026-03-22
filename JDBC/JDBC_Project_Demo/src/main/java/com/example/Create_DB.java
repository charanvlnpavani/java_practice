package main.java.com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Create_DB {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
    static final String USER = "postgres";
    static final String PASSWORD = "1234";

    public static void main(String[] args) {
        String sql = "CREATE TABLE  demo2 (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "age INT" +
                ")";

        try (
                Connection con = DriverManager.getConnection(DB_URL, USER, PASSWORD);
                Statement stm = con.createStatement()) {
            stm.executeUpdate(sql);
            System.out.println("Table created successfully");
        } catch (SQLException e) {
            System.out.println("Exception error: " + e.getMessage());
        }
    }
}