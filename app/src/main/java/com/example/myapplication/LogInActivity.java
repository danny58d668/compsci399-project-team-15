package com.example.myapplication;
import com.google.android.material.button.MaterialButton;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.common.api.ApiException;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.LogInActivity;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
//added imports - Philip
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.android.gms.tasks.OnCompleteListener;
import androidx.annotation.NonNull;
//sdadas
public class LogInActivity extends AppCompatActivity {
    // Firebase Authentication instance
    private FirebaseAuth mAuth;

    // Google sign-in options
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;

    // Google sign-in button
    MaterialButton googleBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        // Initialize Firebase Authentication
        mAuth = FirebaseAuth.getInstance();

        // Initialize Google sign-in options and client
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(getString(R.string.default_web_client_id)).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);

        // Set click listener for Google sign-in button
        googleBtn = findViewById(R.id.btnGoogleSignIn);
        googleBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View w){
                signInGoogle();
            }
        });
    }

    // Google sign-in function
    void signInGoogle(){
        Intent signInIntent = gsc.getSignInIntent();
        startActivityForResult(signInIntent,1000);
    }

    // Handle result of Google sign-in
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Check if result is from Google sign-in
        if (requestCode == 1000) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);

            try {
                // Get Google sign-in account
                GoogleSignInAccount account = task.getResult(ApiException.class);

                // Authenticate with Firebase
                firebaseAuthWithGoogle(account);
            } catch (ApiException e) {
                Log.w("LogInActivity", "onActivityResult: Google sign in failed", e);
                Toast.makeText(getApplicationContext(), "Something went wrong", Toast.LENGTH_SHORT ).show();
            }
        }
    }

    // Authenticate with Firebase using Google sign-in account
    private void firebaseAuthWithGoogle(GoogleSignInAccount acct) {
        Log.d("LogInActivity", "firebaseAuthWithGoogle:" + acct.getId());

        // Get Google sign-in credentials
        AuthCredential credential = GoogleAuthProvider.getCredential(acct.getIdToken(), null);

        // Authenticate with Firebase using Google sign-in credentials
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            Log.d("LogInActivity", "signInWithCredential:success");
                            FirebaseUser user = mAuth.getCurrentUser();

                            // Check if user's email is valid
                            if (user.getEmail().endsWith("@aucklanduni.ac.nz")) {
                                navigateToHomePage();
                            } else {
                                // Sign out user if email is invalid
                                Toast.makeText(getApplicationContext(), "Please sign in with an @auckland.ac.nz email address", Toast.LENGTH_SHORT ).show();
                                FirebaseAuth.getInstance().signOut();
                            }
                        } else {
                            // If sign in fails, display a message to the user.
                            Log.w("LogInActivity", "signInWithCredential:failure", task.getException());
                            Toast.makeText(getApplicationContext(), "Authentication failed.", Toast.LENGTH_SHORT ).show();
                        }
                    }
                });
    }

    // Navigate to home page after login
    public void navigateToHomePage(){
        Log.d("LogInActivity", "Navigating to testActivity");
        Intent intent = new Intent(LogInActivity.this, testActivity.class);
        startActivity(intent);
    }

    //Philip's Google Integration test -<end
    public void goToSignUp(View v) {
        Intent intent = new Intent(this, SignUpActivity.class);
        startActivity(intent);
    }

    public void forgotPw(View v) {
        Intent intent = new Intent(this, ResetPasswordActivity.class);
        startActivity(intent);
    }

    public void signIn(View v) {

        String email = ((TextInputLayout)findViewById(R.id.etSignInEmail)).getEditText().getText().toString();
        String pw = ((TextInputLayout)findViewById(R.id.etSignInPassword)).getEditText().getText().toString();

        if (email.equals("dami") && pw.equals("oh")) {
            Intent i = new Intent(this, MainActivity.class);
            startActivity(i);
        } else {
            Toast.makeText(this, "Invalid username or password!", Toast.LENGTH_LONG).show();
        }
    }

}