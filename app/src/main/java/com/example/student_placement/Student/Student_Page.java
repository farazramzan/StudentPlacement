package com.example.student_placement.Student;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.fragments.Notifications_Student;
import com.example.student_placement.fragments.Selected_Students;
import com.example.student_placement.fragments.Show_Company;
import com.example.student_placement.fragments.Show_PDF;

public class Student_Page extends AppCompatActivity {
EditText std_id;
Button get_companys,get_notifications_std,view_selected,get_pdf;
Intent intent;
    String show;
    Show_Company cmp;
    Bundle bundle;

    String ss;
@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student__page);
    std_id=findViewById(R.id.std_id_af_login);
    view_selected=findViewById(R.id.view_selected_students);
    get_companys=findViewById(R.id.get_company);
    get_pdf=findViewById(R.id.get_pdf_view);
    get_notifications_std=findViewById(R.id.get_students_notifications);
    get_notifications_std.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_std,new Notifications_Student()).addToBackStack(null).commit();;
        }
    });
    view_selected.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_std,new Selected_Students()).addToBackStack(null).commit();
        }
    });
get_companys.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        show=get_id();
        bundle=new Bundle();
        bundle.putString("key",show);
        Show_Company cmp=new Show_Company();
        cmp.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_std,cmp).addToBackStack(null).commit();;
        Toast.makeText(Student_Page.this, ""+show, Toast.LENGTH_SHORT).show();
    }
});
get_pdf.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_std,new Show_PDF()).addToBackStack(null).commit();;
    }
});
        show=get_id();
         bundle=new Bundle();
        bundle.putString("key",show);
        Show_Company cmp=new Show_Company();
        cmp.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_std,cmp).addToBackStack(null).commit();;
        Toast.makeText(Student_Page.this, ""+show, Toast.LENGTH_SHORT).show();
    }
//});

//    }
public String get_id(){
    intent=getIntent();
    String ss=intent.getStringExtra("std_id_to_page");
    return ss;
}
}