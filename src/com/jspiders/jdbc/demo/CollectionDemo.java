package com.jspiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CollectionDemo {
    public static void main(String[] args) {
        System.out.println("Program Starts ");

        String dburl = "jdbc:mysql://localhost:3306/students";
        String user = "root";
        String password = "#Sopa6713";

        try{
            Connection conn = DriverManager.getConnection(dburl, user, password);
            System.out.println("Connected to database successfully");
        }

        catch(SQLException e){
            e.printStackTrace();
            System.out.println("Connection Failed");
        }


        System.out.println("Program Ends ");

    }
}
