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
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.student_placement.Adapters.Recycler_Adapter;
import com.example.student_placement.Adapters.Selected_Students_Adapter;
import com.example.student_placement.R;
import com.example.student_placement.classes.Company;
import com.example.student_placement.classes.Selected;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

public class Selected_Students extends Fragment {
DatabaseReference ref;
    RecyclerView Rc;
    Selected_Students_Adapter Rcdpt;

    List<Selected> datalist;
    String ss;
    public Selected_Students() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_selected__students, container, false);
        ref= FirebaseDatabase.getInstance().getReference().child("Selected");
        Rc=(RecyclerView) view.findViewById(R.id.Rcc_Selected);
        datalist=new ArrayList<>();
        Rc.setLayoutManager(new LinearLayoutManager(getActivity()));
        Rcdpt=new Selected_Students_Adapter(getActivity(),datalist);
        Rc.setAdapter(Rcdpt);
        ref.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                Selected std=snapshot.getValue(Selected.class);
                datalist.add(std);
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
}