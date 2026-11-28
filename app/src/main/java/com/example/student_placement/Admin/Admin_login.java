package com.example.student_placement.Admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Admin_login extends AppCompatActivity {
EditText user,pass;
Button Login_admin,back;
CheckBox checkBox;
FirebaseAuth firebaseAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

init();
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (!isChecked) {
                    // Hide password
                    pass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    // Show password
                    pass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());

                }
            }
        });
firebaseAuth=FirebaseAuth.getInstance();

        Login_admin.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
firebaseAuth.signInWithEmailAndPassword(user.getText().toString(),pass.getText().toString()).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
    @Override
    public void onSuccess(AuthResult authResult) {
        startActivity(new Intent(Admin_login.this,Admin_page.class));
        Toast.makeText(Admin_login.this, "Login successfull", Toast.LENGTH_SHORT).show();
    }
}).addOnFailureListener(new OnFailureListener() {
    @Override
    public void onFailure(@NonNull Exception e) {
        Toast.makeText(Admin_login.this, "Invalid Credential", Toast.LENGTH_SHORT).show();
    }
});

    }
});
    }
    private void init(){
        user=findViewById(R.id.admin_user);
        pass=findViewById(R.id.admin_pass);
        Login_admin=findViewById(R.id.admin_Login_Button);
    checkBox=findViewById(R.id.show_password);
        back=findViewById(R.id.back_button);
    }


}