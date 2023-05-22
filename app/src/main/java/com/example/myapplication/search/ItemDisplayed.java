package com.example.myapplication.search;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import com.example.myapplication.R;

public class ItemDisplayed extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_displayed);

        String name = getIntent().getStringExtra("Name: ");
        String des = getIntent().getStringExtra("Description: ");

        @SuppressLint("MissingInflatedId") TextView dName = findViewById(R.id.DisName);
        @SuppressLint("MissingInflatedId") TextView dDes = findViewById(R.id.DisDesc);

        dName.setText(name);
        dDes.setText(des);

    }
}