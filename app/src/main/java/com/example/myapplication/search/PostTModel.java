package com.example.myapplication.search;

public class PostTModel {
    String name;
    String desc;
    String loc;
    String time;
    String role;
    String post_id;
    String user_id;
    public PostTModel(String name, String desc, String loc, String time, String role, String post_id, String user_id) {
        this.name = name;
        this.desc = desc;
        this.loc = loc;
        this.time = time;
        this.role = role;
        this.post_id = post_id;
        this.user_id = user_id;
    }

    public String getLoc() {return loc;}

    public String getTime() {
        return time;
    }

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public String getPost_id() {
        return post_id;
    }

    public String getUser_id() {
        return user_id;
    }
}
