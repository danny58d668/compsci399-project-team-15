package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class createPostActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);
    }

    Spinner dayOfWeekSpinner = findViewById(R.id.day_of_week_spinner);
    ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
            this, R.array.day_of_week, android.R.layout.simple_spinner_item);

   // adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
   // dayOfWeekSpinner.setAdapter(adapter);
/*
    dayOfWeekSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
        @Override
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            String selectedDayOfWeek = parent.getItemAtPosition(position).toString();
            // Do something with the selected day of the week
        }

        @Override
        public void onNothingSelected(AdapterView<?> parent) {
            // Do nothing
        }
    });
*/
    public void goToSignIn(View v) {
        Intent i = new Intent(this, LogInActivity.class);
        startActivity(i);
    }

}
