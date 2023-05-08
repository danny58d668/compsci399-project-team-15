package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.myapplication.dashboard.DashboardFragment;

public class createPostActivity extends AppCompatActivity {
    private NavController navController;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

    }
    public void create_post(View v) {


        //collect data from create post
        //course number
        EditText course = findViewById(R.id.course_number_edit_text);
        String course_number = course.getText().toString();
        Log.d("Course number", course_number);


        //Weekday
        Spinner weekday = findViewById(R.id.day_of_week_spinner);
        weekday.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                Log.d("weekday:", selectedItem);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
                Log.d("Nothing  ", "onNothingSelected");
            }
        });
        //Gender
        RadioGroup gender = findViewById(R.id.gender_group);


        //Jump back to dashboard
        Button submitButton = findViewById(R.id.post_button);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (gender.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(getApplicationContext(), "Please select gender", Toast.LENGTH_SHORT).show();
                } else {

                    //Intent i = new Intent(createPostActivity.this, DashboardFragment.class);
                    //startActivity(i);

                                        //gpt method
                    Fragment fragment = new DashboardFragment();
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                    transaction.replace(R.id.createPost_activity, fragment);
                    transaction.addToBackStack(null);
                    transaction.commit();

                    /*
                    //gpt2.0
                    // Obtain a reference to the FragmentManager
                    FragmentManager fragmentManager = getSupportFragmentManager();
                    // Create a new instance of the desired fragment
                    DashboardFragment myFragment = new DashboardFragment();
                    // Start a new FragmentTransaction
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    // Replace the current fragment with the desired one
                    fragmentTransaction.replace(R.id.createPost_activity, myFragment);
                    // Add the transaction to the back stack
                    fragmentTransaction.addToBackStack(null);
                    // Commit the transaction
                    fragmentTransaction.commit();
                     */

                    //Log gender
                    int selectedId = gender.getCheckedRadioButtonId();
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String gender_text = selectedRadioButton.getText().toString();
                    Log.d("Gender", gender_text);

                }
            }
        });


    }


}
