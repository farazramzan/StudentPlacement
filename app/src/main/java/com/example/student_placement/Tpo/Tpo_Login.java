package com.example.student_placement.Tpo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.fragments.Add_Company;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Tpo_Login extends AppCompatActivity {
DatabaseReference db;
Intent intent;
String txt1,txt2;
EditText tpo_user,tpo_pass;
Button btn,back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tpo__login);
        init();
        back = findViewById(R.id.back_button);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    db= FirebaseDatabase.getInstance().getReference().child("TPO");
btn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        txt1=tpo_user.getText().toString().trim();
//        txt2=tpo_pass.getText().toString().trim();
        db.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.child(txt1).exists()&&tpo_user.getText().length()>=5){
              Add_Company cc=new Add_Company();
                    intent=new Intent(Tpo_Login.this,Tpo_Page.class);
intent.putExtra("TPO_ID",tpo_user.getText().toString());
                    startActivity(intent);
                    Toast.makeText(Tpo_Login.this,"Login Succesful",Toast.LENGTH_SHORT).show();
                }            
            else{
                    Toast.makeText(Tpo_Login.this, "Invalid Username", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
});
    }
private void init(){
        tpo_user=findViewById(R.id.Tpo_login_Username);
//    tpo_pass=findViewById(R.id.Tpo_login_password);
btn=findViewById(R.id.Tpo_login_btn);
    }


}