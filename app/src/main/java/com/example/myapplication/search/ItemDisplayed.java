package com.example.myapplication.search;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.myapplication.App;
import com.example.myapplication.LogInActivity;
import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;


public class ItemDisplayed extends AppCompatActivity {
    TextView dName, dDes, dLoc, dTime, dRole;
    ImageView dImage;
    GoogleSignInOptions gso;
    GoogleSignInClient gsc;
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

        String post_id = getIntent().getStringExtra("Post_ID");
        String user_id = getIntent().getStringExtra("User_id");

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
        if (role != null && role.equals("1")) {
            dRole.setText("Posted by: Tutor");
            dImage.setImageResource(R.drawable.icons8_training_64);

        } else {
            dRole.setText("Posted by: Student");
            dImage.setImageResource(R.drawable.icons8_student_64);
        }

        Button delete_post = findViewById(R.id.delete_post_btn);
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build();
        gsc = GoogleSignIn.getClient(this,gso);
        GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(this);
        String email = acct.getEmail();
        String login_id = email.substring(0,email.indexOf("@"));
        if (login_id.equals(user_id)) {
            delete_post.setVisibility(View.VISIBLE);
        } else {
            delete_post.setVisibility(View.GONE);
        }
        delete_post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Context context = getBaseContext();
                App delete = new App(context);
                delete.delete_post(context,Integer.parseInt(post_id), user_id);
                Intent i = new Intent(ItemDisplayed.this, MainActivity.class);
                startActivity(i);
                    }
                });

    }
}

