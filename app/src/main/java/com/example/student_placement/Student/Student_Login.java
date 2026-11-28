package com.example.student_placement.Student;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Student_Login extends AppCompatActivity {
EditText Std_user_login;
DatabaseReference ref;
Button btn,back;
    Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student__login);
    Std_user_login=findViewById(R.id.Student_Username_login);
        back = findViewById(R.id.back_button);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        ref= FirebaseDatabase.getInstance().getReference().child("Student");
btn=findViewById(R.id.Student_Login_Button);
btn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {


                if(snapshot.child(Std_user_login.getText().toString()).exists()){
                    intent=new Intent(Student_Login.this, Student_Page.class);
                    intent.putExtra("std_id_to_page",Std_user_login.getText().toString());
                    Toast.makeText(Student_Login.this, "Login Succesful", Toast.LENGTH_SHORT).show();
startActivity(intent);
                }
                else{
                    Toast.makeText(Student_Login.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
});
    }
}