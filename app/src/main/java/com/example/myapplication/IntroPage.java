package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

public class IntroPage extends AppCompatActivity {
    ImageView imglog;
    TextView txv;
    Animation top_anim, bottom_anim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro_page);

        imglog = findViewById(R.id.imageView23);
        txv = findViewById(R.id.textView3);

        top_anim = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        bottom_anim = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);

        imglog.setAnimation(top_anim);
        txv.setAnimation(bottom_anim);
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