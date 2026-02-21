package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "root"; 

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

            String sql = "CREATE TABLE students (" +
                         "id INT PRIMARY KEY AUTO_INCREMENT, " +
                         "name VARCHAR(50), " +
                         "age INT)";

            Statement stmt = con.createStatement();
            stmt.executeUpdate(sql);

            System.out.println("Table created successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}