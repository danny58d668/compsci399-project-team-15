package com.example.myapplication.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
public class App {

    private Connection connect(){
        // Creates connection to SQL DB - DO NOT REMOVE
        String url = "jdbc:sqlite:StudyPalDB.db";
        Connection conn = null;
        try {
            System.out.println("try connect database");
            conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement();
            System.out.println("Connected database");

        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }


    public ArrayList<ArrayList<String>> selectAll() {
        // Function that selects all Courses from the DB and returns them as a nested
        // list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();

        String sql = "SELECT * FROM courses";
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                ArrayList<String> sub_list = new ArrayList<>();
                sub_list.add(rs.getString("course_id"));
                sub_list.add(rs.getString("course_name"));
                return_list.add(sub_list);
                System.out.println("Sub list--");
                System.out.println(rs.getString("course_id"));
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("app print list");
        System.out.println(return_list);
        return return_list;
    }



}  