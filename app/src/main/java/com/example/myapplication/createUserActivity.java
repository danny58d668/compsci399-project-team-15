package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import com.example.myapplication.search.PostTModel;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

import java.util.ArrayList;

public class createUserActivity extends AppCompatActivity {
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;
    String[] user_data = new String[6];
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_user);
        Button mDatePickerButton = findViewById(R.id.datePickerButton);

        mDatePickerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        createUserActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // Do something with the selected date
                                Log.d("BIRTHDAY:", String.format("%d/%d/%d", dayOfMonth, month+1, year));
                                user_data[3] = String.format("%d/%d/%d", dayOfMonth, month+1, year);
                            }
                        },
                        year, month, day);
                datePickerDialog.show();

            }
        });
        Context context = getBaseContext();
        App majorsApp = new App(context);

        //call allMajors from database
        ArrayList<ArrayList<String>> majors = majorsApp.getAllMajors(context);
        ArrayList<String> allMajorsName = new ArrayList<>();

        //get user id
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(this);
        String email = acct.getEmail();
        String user_id = email.substring(0,email.indexOf("@"));
        user_data[0] = user_id;
        user_data[1] = email;


        //Log display gender option
        RadioGroup display_gender = findViewById(R.id.gender_display);
        display_gender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton radioButton = findViewById(checkedId);
                String selectedValue = radioButton.getText().toString();
                // Use the selectedValue as needed
                Log.d("display gender radio btn: ", selectedValue);
                String yes = "Yes";
                Boolean display_gender_boo = selectedValue.equals(yes);
                user_data[4] = String.valueOf(display_gender_boo ? 1 : 0);
            }
        });

        RadioGroup gender_selection = findViewById(R.id.gender_selection);
        gender_selection.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton radioButton = findViewById(checkedId);
                String selectedValue = radioButton.getText().toString();
                // Use the selectedValue as needed
                Log.d("select gender radio btn: ", selectedValue);
                user_data[2] = selectedValue;
            }
        });



        // here do major
        extracteMajorNames(majors, allMajorsName);
        AutoCompleteTextView major_list = findViewById(R.id.major1AutoCompleteTextView);
        //setup adapter
        ArrayAdapter<String> majorAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, allMajorsName);
        major_list.setAdapter(majorAdapter);


        //save to DB and jump to dashboard
        Button button = (Button) findViewById(R.id.save_register_btn);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Log.d("BUTTONS", "next page button");
                Intent i = new Intent(createUserActivity.this, MainActivity.class);
                Context context = getBaseContext();
                App create = new App(context);

                // get major input
                String major = major_list.getText().toString();
                user_data[5] = major;
                Log.d("MAJOOOOOOOOOOOOOOOOOOOOOR", major);
                Log.d("CREATE USER TEST PRINt USER_DATA   :", String.format("userID  %s | EMAIL %s |GENDER  %s |DOB %s |SHOWGENDER %d |MAJOR %s ",user_data[0], user_data[1], user_data[2], user_data[3], Integer.parseInt(user_data[4]),user_data[5]));
                create.addUser(user_data[0], user_data[1], user_data[2], user_data[3], Integer.parseInt(user_data[4]),user_data[5] ,context);
                startActivity(i);
            }
        });
    }

    private void extracteMajorNames(ArrayList<ArrayList<String>> majors, ArrayList<String> allMajorsName) {
        for (int i = 0; i < majors.size(); i++){
            allMajorsName.add(majors.get(i).get(1));
        }
    }

}


