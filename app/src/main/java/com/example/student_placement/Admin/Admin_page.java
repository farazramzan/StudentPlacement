package com.example.student_placement.Admin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.student_placement.R;
import com.example.student_placement.fragments.Student_Fragment;
import com.example.student_placement.fragments.Tpo_Fragment;

public class Admin_page extends AppCompatActivity {
Button add_std,add_tpo,back;
    FragmentManager fm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_page);
        init();
        events();

    }
    private void init(){
        add_std=findViewById(R.id.Add_Student);
        add_tpo=findViewById(R.id.Add_tpo);
    back=findViewById(R.id.back_button);
    }
    private void events(){
        add_std.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm=getSupportFragmentManager();
                fm.beginTransaction().replace(R.id.fragment1,new Student_Fragment()).addToBackStack(null).commit();
            }
        });
        add_tpo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm=getSupportFragmentManager();
                fm.beginTransaction().replace(R.id.fragment1,new Tpo_Fragment()).addToBackStack(null).commit();
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }
}