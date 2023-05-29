package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.myapplication.App;

import com.example.myapplication.dashboard.DashboardFragment;
//Pull userID
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

import java.util.ArrayList;
// auth on course number, valid course ids
//UI design
//instructions on UI tool tip
//dashboard UI, different in header/color


public class createPostActivity extends AppCompatActivity {
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

    }
    public void create_post(View v) {
        //Gender
        RadioGroup gender = findViewById(R.id.gender_group);
        RadioGroup tutor = findViewById(R.id.tutor);
        EditText course = findViewById(R.id.course_number_edit_text);
        String course_number = course.getText().toString();

        //get user id
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(this);
        String email = acct.getEmail().toString();
        String user_id = email.substring(0,email.indexOf("@"));

        //Jump back to dashboard
        Button submitButton = findViewById(R.id.post_button);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //check if user input all fields
                if (gender.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(getApplicationContext(), "Please select gender", Toast.LENGTH_SHORT).show();
                } else {


                    //Return to dashboard
                    Fragment fragment = new DashboardFragment();
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                    transaction.replace(R.id.createPost_activity, fragment);
                    transaction.addToBackStack(null);
                    transaction.commit();
                    Toast.makeText(getApplicationContext(), "Post Created", Toast.LENGTH_LONG).show();


                    //collect data from create post
                    //course number
                    Log.d("Course number", course_number);
                    //Weekday
                    Spinner weekday = findViewById(R.id.day_of_week_spinner);
                    final String[] weekday_str = new String[1];
                    weekday.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                            weekday_str[0] = parent.getItemAtPosition(position).toString();
                            Log.d("weekday:", weekday_str[0]);
                        }
                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {
                            // Do nothing
                            Log.d("Nothing  ", "onNothingSelected");
                        }
                    });

                    //create_post
                    //Log gender
                    int selectedId = gender.getCheckedRadioButtonId();
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String gender_text = selectedRadioButton.getText().toString();
                    Log.d("Gender", gender_text);

                    //Location
                    EditText location = findViewById(R.id.location_edit);
                    String location_str = location.getText().toString();
                    Log.d("Location", location_str);


                    //Description
                    EditText description = findViewById(R.id.description_edit);
                    String description_str = description.getText().toString();
                    Log.d("Description", description_str);

                    //tutor
                    int tutor_id = tutor.getCheckedRadioButtonId();
                    RadioButton radio_btn = findViewById(tutor_id);
                    String tutorship = radio_btn.getText().toString();
                    Log.d("Tutor", ""+tutorship);

                    //Add posts to database
                    Context context = getBaseContext();
                    App post = new App(context);
                    post.create_post(context, user_id, course_number, description_str, location_str,weekday_str[0], gender_text);

                    finish();
                }
            }
        });
    }



}
