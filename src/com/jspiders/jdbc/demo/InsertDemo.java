package com.jspiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDemo {
    public static void main(String[] args) {
        System.out.println("Program Starts ");

        String dburl = "jdbc:mysql://localhost:3306/appusers";
        String user = "root";
        String password = "#Sopa6713";

        String insertsql = "insert into appusers.users values(4,'Raju','9876540210','pass@1923')";

        try{
            Connection conn = DriverManager.getConnection(dburl, user, password);
            System.out.println("Connected to appusers database successfully");

           Statement stmt = conn.createStatement();
         int rowsaffected =  stmt.executeUpdate(insertsql);
            System.out.println(rowsaffected+" row(s) added successfully");

        }

        catch(SQLException e){
            e.printStackTrace();
            System.out.println("Connection Failed to appusers database ");
        }


        System.out.println("Program Ends ");
    }
}
