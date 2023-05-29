package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.myapplication.dashboard.DashboardFragment;
//Pull userID
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

import java.util.ArrayList;

public class createPostActivity extends AppCompatActivity {
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

        RadioGroup gender = findViewById(R.id.gender_group);
        RadioGroup tutor = findViewById(R.id.tutor);


        //get user id
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(this);
        String email = acct.getEmail().toString();
        String user_id = email.substring(0,email.indexOf("@"));

        Context context = getBaseContext();
        App course_app = new App(context);
        ArrayList<String> all_course_name = course_app.get_course_name(context);
        AutoCompleteTextView course_list = findViewById(R.id.courseAutoCompleteTextView);
        //setup adapter
        ArrayAdapter<String> course_Adapter = new ArrayAdapter<String>(createPostActivity.this, android.R.layout.simple_list_item_1, all_course_name);
        course_list.setAdapter(course_Adapter);
        Button create_post = findViewById(R.id.post_button);
        create_post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = new DashboardFragment();
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.createPost_activity, fragment);
                transaction.addToBackStack(null);
                transaction.commit();
                Toast.makeText(getApplicationContext(), "Post Created", Toast.LENGTH_LONG).show();

                //collect data from create post
                //course number

                //call all course names from database

                String course = course_list.getText().toString();
                Log.d("Course number", course);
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
                App post = new App(context);
                post.create_post(context, user_id, course, description_str, location_str,weekday_str[0], gender_text);
                finish();
            }
        });
    }
}
