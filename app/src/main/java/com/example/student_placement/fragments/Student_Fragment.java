package com.example.student_placement.fragments;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.classes.Student;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Random;


public class Student_Fragment extends Fragment  {
Button back_btn,submit;
EditText std_id,std_name,std_username,std_pass;
Spinner Branch,percentage;
    Random random;
Student std_class;
DatabaseReference db;
    public Student_Fragment() {
        // Required empty public constructor
    }
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
View view=inflater.inflate(R.layout.fragment_student_, container, false);
        // Inflate the layout for this fragment
        db=FirebaseDatabase.getInstance().getReference().child("Student");
        std_id=view.findViewById(R.id.student_id);
        std_name=view.findViewById(R.id.student_name);
        std_pass=view.findViewById(R.id.student_password);
        submit=view.findViewById(R.id.Insert_Student);
Branch=view.findViewById(R.id.Branchs);
percentage=view.findViewById(R.id.Percantage);
       random =new Random();
std_id.setText("Student" +String.valueOf(random.nextInt(10000000)));
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                std_class=new Student();
                std_class.setStudent_id(std_id.getText().toString());
                std_class.setStudent_Name(std_name.getText().toString());
                std_class.setStudent_Password(std_pass.getText().toString());
                std_class.setBranch(Branch.getSelectedItem().toString());
                std_class.setPercent(percentage.getSelectedItem().toString());
                db.child(std_class.getStudent_id()).setValue(std_class);
                Toast.makeText( getActivity(),"Data Added "+std_id.getText().toString(), Toast.LENGTH_SHORT).show();
                std_id.setText("Student" +String.valueOf(random.nextInt(10000000)));
                std_name.setText("");
                std_pass.setText("");
            }
        });
        return view;
    }
}