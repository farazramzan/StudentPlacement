package com.example.student_placement.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.student_placement.Adapters.Recycler_Adapter;
import com.example.student_placement.R;
import com.example.student_placement.classes.Company;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;


public class Show_Company extends Fragment {
TextView show_std_id;
String Id;
    RecyclerView Rc;
    Recycler_Adapter Rcdpt;
    DatabaseReference ref;
    List<Company> datalist;
    String ss;
    public Show_Company() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_show__company, container, false);
show_std_id=view.findViewById(R.id.show_id);
Bundle bundle=getArguments();

if(bundle!=null) {
    ss = bundle.getString("key");
    show_std_id.setText(ss);
}
        ref= FirebaseDatabase.getInstance().getReference().child("Company");
        Rc=(RecyclerView) view.findViewById(R.id.Rcc);
        datalist=new ArrayList<>();
        Rc.setLayoutManager(new LinearLayoutManager(getActivity()));
        Rcdpt=new Recycler_Adapter(getActivity(),datalist);
        Rc.setAdapter(Rcdpt);
        ref.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                Company cmp=snapshot.getValue(Company.class);
                datalist.add(cmp);
                Rcdpt.notifyDataSetChanged();
            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {

            }

            @Override
            public void onChildRemoved(@NonNull DataSnapshot snapshot) {

            }

            @Override
            public void onChildMoved(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }


        });
        return view;
    }
public String std_id_get(){
        return ss;}


}