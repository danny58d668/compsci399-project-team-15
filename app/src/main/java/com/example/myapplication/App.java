package com.example.myapplication;
import android.Manifest;
import android.content.Context;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import android.content.Context;
public class App {

    private Context context;

    public App(Context context){
        this.context = context;
    }
    private Connection connect(Context context) throws SQLException {
        File dbFile = context.getDatabasePath("StudyPalDB.db");
        String path = dbFile.getAbsolutePath();
        System.out.println(path);
        String url = "jdbc:sqlite:" + path;
        Connection conn = null;
        try {
            System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(url);
            System.out.println("Connected to database!");
        } catch (SQLException e) {
            System.out.println("Failed to connect to database: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
        return conn;
    }

    public ArrayList<ArrayList<String>> selectAll(Context context) {
        // Function that selects all Courses from the DB and returns them as a nested
        // list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();

        String sql = "SELECT * FROM courses";
        try {
            Connection conn = this.connect(context);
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