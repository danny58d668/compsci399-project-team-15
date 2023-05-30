package com.example.myapplication;
import android.content.Context;

import java.io.File;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import android.util.Log;

public class App {

    private Context context;

    public App(Context context){
        this.context = context;
    }
    //reupload libsqlitejdbc.so every time restart this app!!
    //data/app/com.example.myapplication-2/lib/x86(or x86_64)/libsqlitejdbc.so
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
                //System.out.println(rs.getString("course_id"));
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
       // System.out.println("app print list");
       // System.out.println(return_list);
        return return_list;
    }
    public ArrayList<ArrayList<String>> selectLike(String input, Context context) {
        // Function to select courses based off of user input, takes a single string as
        // input and returns nested list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();
        String sql = String.format("SELECT * FROM courses WHERE courses.course_id LIKE '%%%s%%'", input); 
        System.out.print(sql);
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
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }

    public boolean findUser(String input, Context context) {
        // Function to find whether a user has been created or not, takes user email as
        // input and returns True or False Bool

        String sql = String.format("SELECT EXISTS(SELECT 1 FROM users WHERE user_email='%s')", input);
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            String a = rs.getString(1);
            Boolean boolReturn = rs.getBoolean(1);
            conn.close();
            return (boolReturn);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }
    public int find_major_id(String major, Context context) {
        // Function to find major id inside database.

        String sql = String.format("SELECT major_id FROM Major WHERE major LIKE '%s'", major);
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            int a = rs.getInt(1);
            Log.d("MAJOR ID FROM DB ", String.valueOf(a));
            conn.close();

            return (a);
        } catch (SQLException e) {
            Log.d("find_major_id error",e.getMessage());
            return 1; //Academic English Studies
        }

    }

    public String find_major(int major_id, Context context){
        String sql = String.format("SELECT major FROM Major WHERE major_id LIKE %d", major_id);
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            Log.d("SQL Exe == ", sql);
            String a = "";
            if (rs.next()) {
                a = rs.getString(1);
            }
            //Log.d("FIND MAJOR PRINT ", a);
            conn.close();
            return a;
        }
        catch (SQLException e){
            Log.d("find_major error : ",e.getMessage());
            return "";
        }
    }


    public void addUser(String username, String email, String gender, String birthday, int show_gender, String major, Context context) {
        // Function to add user to the db
        int major_id = this.find_major_id(major,context);

        String sql = String.format("INSERT INTO users VALUES ('%s', '%s', '%s', '%s', '%d', '%d')", username, email,gender, birthday,show_gender, major_id);
        System.out.print(sql);
        try {
            if (!findUser(email, context)) {
                Connection conn = this.connect(context);
                conn.setAutoCommit(false);
                Statement stmt = conn.createStatement();
                Log.d("ADD USER IS NOT WORKING ", sql);
                stmt.execute(sql);
                conn.commit();
                conn.close();
            }
            else{
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public ArrayList<ArrayList<String>> get_post(Context context){
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();
        String sql = "SELECT * FROM posts";
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                ArrayList<String> sub_list = new ArrayList<>();
                sub_list.add(rs.getString("subject"));
                sub_list.add(rs.getString("description"));
                sub_list.add(rs.getString("location"));
                sub_list.add(rs.getString("time"));
                sub_list.add(rs.getString("tutor"));
                sub_list.add(rs.getString("post_id"));
                sub_list.add(rs.getString("user_id"));
                //System.out.println(rs.getString("post_id"));
                return_list.add(sub_list);
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }
    public void create_post(Context context, String user_id, String subject, String description, String location, String time, String gender) {

        String sql = String.format("INSERT INTO posts(user_id, subject, description, location, time, gender) VALUES ('%s', '%s', '%s', '%s', '%s', '%s')", user_id, subject, description, location, time, gender);
        try {

            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            conn.commit();
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
    }
    public void delete_post(Context context,int post_id, String user_id) {

        String sql = String.format("DELETE FROM posts where post_id like %d AND user_id LIKE '%s'", post_id, user_id);
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            conn.commit();
            conn.close();
            Log.d("DELETED POST FROM  ", String.format("%d by %s", user_id, post_id));
        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
    }


    public ArrayList<ArrayList<String>> get_user_post_data(String user_id_input, Context context){
            //1 for tutor, 0 for student
            //column called tutor
            ArrayList<ArrayList<String>> return_list = new ArrayList<>();
            String sql = String.format("SELECT COUNT() AS tutor_count FROM posts WHERE user_id='%s' AND tutor=1", user_id_input);
            String sql2 = String.format("SELECT COUNT() AS student_count FROM posts WHERE user_id='%s' AND tutor=0", user_id_input);
            try {
                Connection conn = this.connect(context);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                // loop through the result set
                while (rs.next()) {
                    ArrayList<String> sub_list = new ArrayList<>();
                    sub_list.add(rs.getString("tutor_count"));
                    return_list.add(sub_list);
                }
                ResultSet rs2 = stmt.executeQuery(sql2);
                    // loop through the result set
                    while (rs2.next()) {
                        ArrayList<String> sub_list = new ArrayList<>();
                        sub_list.add(rs.getString("student_count"));
                        return_list.add(sub_list);
                    }
                    conn.close();

                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            return return_list;
        }

        public ArrayList<String> get_user_details(String user_id_input, Context context){
            ArrayList<String> return_list = new ArrayList<>();
            String sql = String.format("SELECT * FROM users WHERE user_id='%s'", user_id_input);
            try {
                Connection conn = this.connect(context);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                // loop through the result set
                while (rs.next()) {
                    return_list.add(rs.getString("gender"));
                    return_list.add(rs.getString("birthday"));
                    return_list.add(this.find_major(rs.getInt("major_id"),context));
                }
                conn.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            return return_list;
        }

        // get all the data from Major table
        public ArrayList<ArrayList<String>> getAllMajors(Context context){
            ArrayList<ArrayList<String>> return_list = new ArrayList<>();
            String sql = "SELECT * FROM Major";
            try {
                Connection conn = this.connect(context);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);

                // loop through the result set
                while (rs.next()) {
                    ArrayList<String> sub_list = new ArrayList<>();
                    sub_list.add(rs.getString("major_id"));
                    sub_list.add(rs.getString("major"));
                    return_list.add(sub_list);
                }
                conn.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            return return_list;
        }
    public ArrayList<String> get_course_name(Context context){
        ArrayList<String> return_list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try {
            Connection conn = this.connect(context);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                return_list.add(rs.getString("course_id"));
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }
    }
