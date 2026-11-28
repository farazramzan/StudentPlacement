package com.example.student_placement.Admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.student_placement.R;
import com.example.student_placement.Student.Student_Login;
import com.example.student_placement.Tpo.Tpo_Login;

public class Category extends AppCompatActivity {
TextView txt1;
StringBuilder str;
Button btn,btn1,btn2;
ImageView img1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);
init();
animate();
Btn_Methods();
    }
private  void init(){
        img1=findViewById(R.id.img_category);
    btn=findViewById(R.id.Admin_btn);
    txt1=findViewById(R.id.Continue);
    btn2=findViewById(R.id.Student_btn);
    btn1=findViewById(R.id.Tpo_btn);
}
private void Btn_Methods(){
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Category.this, Admin_login.class));
            }
        });
    btn1.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            startActivity(new Intent(Category.this, Tpo_Login.class));
        }
    });
    btn2.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            startActivity(new Intent(Category.this, Student_Login.class));
        }
    });


}

    private void animate()

    {
        str=new StringBuilder();
        str.append("Continue As");
        new CountDownTimer(3000,1000){

            @Override
            public void onTick(long millisUntilFinished) {
                str.append(".");
                txt1.setText(str);
            }

            @Override
            public void onFinish() {
                str.setLength(0);
                str.append("Continue As");
                txt1.setText(str);
                start();
            }
        }.start();
    }
}