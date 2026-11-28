package com.example.student_placement.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_placement.R;
import com.example.student_placement.classes.TPO;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Random;

public class Tpo_Fragment extends Fragment {
EditText tpo_id,tpo_Name,tpo_pass;
Button tpo_Add;
    Random random;
DatabaseReference ref;
TPO tpo;
    public Tpo_Fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_tpo_, container, false);
        // Inflate the layout for this fragment
        ref= FirebaseDatabase.getInstance().getReference().child("TPO");
        random=new Random();

        tpo_id=view.findViewById(R.id.Tpo_id);
        tpo_Name=view.findViewById(R.id.Tpo_Name);
        tpo_pass=view.findViewById(R.id.Tpo_password);
        tpo_Add=view.findViewById(R.id.Tpo_Insert);
        tpo_id.setText("Tpo" +String.valueOf(random.nextInt(10000000)));
        tpo_Add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               tpo=new TPO();
                tpo.setTPO_id(tpo_id.getText().toString());
                tpo.setTPO_Name(tpo_Name.getText().toString());
                tpo.setTPO_Password(tpo_pass.getText().toString());
                ref.child(tpo.getTPO_id()).setValue(tpo);
                Toast.makeText(getActivity(), "TPO"+tpo.getTPO_id(), Toast.LENGTH_SHORT).show();
                tpo_id.setText("Tpo" +String.valueOf(random.nextInt(10000000)));
                tpo_Name.setText("");
                tpo_pass.setText("");
            }
        });
        return view;
    }
}