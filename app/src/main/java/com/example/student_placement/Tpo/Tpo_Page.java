package com.example.student_placement.Tpo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.fragments.Add_Company;
import com.example.student_placement.fragments.Notifications_TPO;
import com.example.student_placement.fragments.Selected_Students;
import com.example.student_placement.fragments.Show_PDF;

public class Tpo_Page extends AppCompatActivity {
    Button Get_Company,get_selected,get_pdf, back,Notify;
    FragmentManager fm;
    String TPO_ID_get;
    Intent intent;
    String show_tpo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tpo__page);
        Get_Company = findViewById(R.id.get_company);
        get_pdf=findViewById(R.id.get_pdf_tpo);
        back = findViewById(R.id.back_button);
        get_selected=findViewById(R.id.Selectd_Students_get);
        Notify=findViewById(R.id.get_Notifications_tpo);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        get_pdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_tpo,new Show_PDF()).addToBackStack(null).commit();
            }
        });
        get_selected.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_tpo,new Selected_Students()).addToBackStack(null).commit();
            }
        });
        Notify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_tpo,new Notifications_TPO()).addToBackStack(null).commit();
            }
        });
        show_tpo=get_tpo_id();
        Bundle bundle=new Bundle();
        bundle.putString("key",show_tpo);
        Add_Company cmp=new Add_Company();
        cmp.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_tpo,cmp).addToBackStack(null).commit();
        Get_Company.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               ;
                Toast.makeText(Tpo_Page.this, ""+show_tpo, Toast.LENGTH_SHORT).show();
                Bundle bundle=new Bundle();
                bundle.putString("key",show_tpo);
                Add_Company cmp=new Add_Company();
                cmp.setArguments(bundle);
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_tpo,cmp).addToBackStack(null).commit();

            }
        });
    }
    public String get_tpo_id(){
        intent=getIntent();
        String ss=intent.getStringExtra("TPO_ID");
        return ss;
    }

}