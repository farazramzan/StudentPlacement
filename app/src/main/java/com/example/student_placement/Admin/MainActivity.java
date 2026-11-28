package com.example.student_placement.Admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.student_placement.R;

public class MainActivity extends AppCompatActivity {
ProgressBar progressBar;

TextView txt1,txt2;
int a=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
progressBar=findViewById(R.id.progressBar);

txt1=findViewById(R.id.textView2);
new CountDownTimer(1800,10){
    @Override
    public void onTick(long millisUntilFinished) {
a=a+1;
progressBar.setProgress(a);
txt1.setText(a+"%");
    }
    @Override
    public void onFinish() {
        progressBar.setProgress(100);
        txt1.setText("100%");
Toast.makeText(MainActivity.this,"Welcome",Toast.LENGTH_SHORT).show();
startActivity(new Intent(MainActivity.this, Category.class));
finish();

    }
}.start();
    }
}