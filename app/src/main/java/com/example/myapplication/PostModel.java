package com.example.myapplication;

public class PostModel {
    String name;
    String Description;

    public PostModel(String name, String description) {
        this.name = name;
        Description = description;
    }



    public String getName() {
        return name;
    }

    public String getDescription() {
        return Description;
    }
}
