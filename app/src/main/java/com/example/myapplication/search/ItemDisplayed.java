package com.example.myapplication.search;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.myapplication.R;

public class ItemDisplayed extends AppCompatActivity {
    TextView dName, dDes, dLoc, dTime, dRole;
    ImageView dImage;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_displayed);

        String name = getIntent().getStringExtra("Name: ");
        String des = getIntent().getStringExtra("Description: ");
        String loc = getIntent().getStringExtra("Location: ");
        String time = getIntent().getStringExtra("Date&Time: ");
        String role = getIntent().getStringExtra("Posted by: ");

        dName = findViewById(R.id.DisName);
        dDes = findViewById(R.id.DisDesc);
        dLoc = findViewById(R.id.DisLoc);
        dTime = findViewById(R.id.DisTime);
        dRole = findViewById(R.id.DisRole);
        dImage = findViewById(R.id.DisImage);


        dName.setText("Course Name: " + name);
        dDes.setText("Description: " + des);
        dLoc.setText("Location: " + loc);
        dTime.setText("Date & Time: " + time);
        if(role != null && role.equals("1")){
            dRole.setText("Posted by: Tutor");
            dImage.setImageResource(R.drawable.icons8_training_64);

        }else{
            dRole.setText("Posted by: Student");
            dImage.setImageResource(R.drawable.icons8_student_64);
        }

    }
}
