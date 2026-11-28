package com.example.student_placement.fragments;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.Tpo.Tpo_Login;
import com.example.student_placement.classes.Company;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Random;


public class Add_Company extends Fragment {
EditText company_id,company_name,job_desc,Tpo_id_cmp;
Button btn;
DatabaseReference ref;
Tpo_Login login;
    Intent intent;

    public Add_Company() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_add__company, container, false);

        // Inflate the layout for this fragment
        ref= FirebaseDatabase.getInstance().getReference().child("Company");
company_id=view.findViewById(R.id.Company_id);
        company_name=view.findViewById(R.id.Company_Name);
        job_desc=view.findViewById(R.id.Job_desc);
     btn=view.findViewById(R.id.Add_Company_btn);
Tpo_id_cmp=view.findViewById(R.id.Tpo_id_cmp);
        Bundle bundle=getArguments();
        if(bundle!=null) {
            String ss = bundle.getString("key");
            Tpo_id_cmp.setText(ss);
            Tpo_id_cmp.setEnabled(false);
        }
    Random random=new Random();
    company_id.setText("Company"+String.valueOf(random.nextInt(10000000)));
     btn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Company cmp=new Company();
            cmp.setCompany_Id(company_id.getText().toString());
            cmp.setCompany_Name(company_name.getText().toString());
            cmp.setJob_Description(job_desc.getText().toString());
            cmp.setTpo_Id(Tpo_id_cmp.getText().toString());
            ref.child(company_id.getText().toString()).setValue(cmp);
            Toast.makeText(getActivity(), "Data Inserted Succesfully", Toast.LENGTH_SHORT).show();

        }
    });

        return view;
    }

}