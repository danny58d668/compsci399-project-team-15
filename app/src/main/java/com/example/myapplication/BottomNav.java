package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class BottomNav extends AppCompatActivity {


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);
    }

/*
    BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
bottomNavigationView.setOnNavigationItemSelectedListener(
        new BottomNavigationView.OnNavigationItemSelectedListener() {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    // Handle the home item click
                    Intent homeIntent = new Intent(CurrentActivity.this, HomeActivity.class);
                    startActivity(homeIntent);
                    return true;
                case R.id.navigation_dashboard:
                    // Handle the dashboard item click
                    Intent dashboardIntent = new Intent(CurrentActivity.this, DashboardActivity.class);
                    startActivity(dashboardIntent);
                    return true;
                case R.id.navigation_notifications:
                    // Handle the notifications item click
                    Intent notificationsIntent = new Intent(CurrentActivity.this, NotificationsActivity.class);
                    startActivity(notificationsIntent);
                    return true;
            }
            return false;
        }
    });
*/


}
