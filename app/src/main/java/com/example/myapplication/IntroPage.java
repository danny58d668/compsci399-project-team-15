package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

public class IntroPage extends AppCompatActivity {
    ImageView logo;
    TextView bottomText;

    Animation topAnim, bottomAnim;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro_page);

        logo = findViewById(R.id.logoimg);
        bottomText = findViewById(R.id.bottomtext);

        topAnim = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        bottomAnim = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);


        // set the animation on image and text
        logo.setAnimation(topAnim);
        bottomText.setAnimation(bottomAnim);

        //a post delay that will lead to signon page
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(IntroPage.this, LogInActivity.class);
                startActivity(intent);
                finish();
            }
        }, 5000);

    }
}