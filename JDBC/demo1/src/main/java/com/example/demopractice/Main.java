package com.example.demopractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    static final String DB_CONNECTOR = "jdbc:postgresql://localhost:5432/postgres";
    static final String USER = "postgres";
    static final String PASS = "1234";

    static final String CREATE_QUERY = "CREATE TABLE IF NOT EXISTS demo4 (" +
            "name VARCHAR(12), " +
            "pass VARCHAR(12)" +
            ")";

    static final String INSERT_QUERY = "INSERT INTO demo4(name, pass) VALUES ('charan', 'charan123')";
    static final String SELECT_QUERY = "SELECT * FROM demo4";

    public static void main(String[] args) {
        try (
                Connection con = DriverManager.getConnection(DB_CONNECTOR, USER, PASS);
                Statement stm = con.createStatement()) {
            stm.executeUpdate(CREATE_QUERY);
            System.out.println("Table ready");

            stm.executeUpdate(INSERT_QUERY);
            System.out.println("Data inserted successfully");

            ResultSet rs = stm.executeQuery(SELECT_QUERY);

            while (rs.next()) {
                String name = rs.getString("name");
                String pass = rs.getString("pass");

                System.out.println("Name: " + name);
                System.out.println("Pass: " + pass);
                System.out.println("-------------------");
            }

        } catch (SQLException e) {
            System.out.println("Execution error: " + e.getMessage());
        }
    }
}