package com.example.myapplication;
import com.google.android.material.button.MaterialButton;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.common.api.ApiException;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

//sdadas
public class LogInActivity extends AppCompatActivity {
    //Philip test google login code

    GoogleSignInOptions gso;
    GoogleSignInClient gsc;
    //if your going to change button type change the materialbutton declareation
    MaterialButton googleBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        //Philip google button
        googleBtn = findViewById(R.id.btnGoogleSignIn);
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);

        googleBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View w){
                signInGoogle();
            }
        });
    }
    //Philip's Google Integration test
    void signInGoogle(){
        Intent signInIntent = gsc.getSignInIntent();
        startActivityForResult(signInIntent,1000);
    }
    @Override
    //Google Authentication
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);

            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                String email = account.getEmail();
                if (email.endsWith("@aucklanduni.ac.nz")) {
                    Log.d("LogInActivity", "onActivityResult: Google sign in successful");
                    Context context = getBaseContext();
                    App user = new App(context);
                    Boolean check_DB = user.findUser(email,context);
                    Log.d("Boolean checking: ", String.valueOf(check_DB));
                    if (check_DB){
                        navigateToHomePage();
                    }
                    else{
                        new_user_signup();
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Please sign in with an @auckland.ac.nz email address", Toast.LENGTH_SHORT ).show();
                    GoogleSignIn.getClient(this, GoogleSignInOptions.DEFAULT_SIGN_IN).signOut();
                }
            } catch (ApiException e) {
                Log.w("LogInActivity", "onActivityResult: Google sign in failed", e);
                Toast.makeText(getApplicationContext(), "Something went wrong", Toast.LENGTH_SHORT ).show();
            }
        }
    }
    //navigation after login
    public void navigateToHomePage(){
        Log.d("LogInActivity", "Navigating to testActivity");
        Intent intent = new Intent(LogInActivity.this, MainActivity.class);
        startActivity(intent);
    }
    public void new_user_signup(){
        Log.d("LogInActivity", "Navigating to Personal_info");
        Intent intent = new Intent(LogInActivity.this, createUserActivity.class);
        startActivity(intent);
    }
    //Philip's Google Integration test -<end



    }

