package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.example.myapplication.search.PostTModel;

import java.util.ArrayList;

public class Search extends AppCompatActivity {

    ArrayList<PostTModel> postTModels = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
    }

    private void setUpPostTModels(){
    // setup
        //Context context = getContext();

    }
}