package com.example.myapplication.search;

public class PostTModel {
    String name;
    String desc;
    String loc;
    String time;
    String role;

    public PostTModel(String name, String desc, String loc, String time, String role) {
        this.name = name;
        this.desc = desc;
        this.loc = loc;
        this.time = time;
        this.role = role;
    }

    public String getLoc() {
        return loc;
    }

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
}
