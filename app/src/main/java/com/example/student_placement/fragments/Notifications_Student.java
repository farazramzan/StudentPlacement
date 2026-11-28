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

import com.example.student_placement.Adapters.Notification_Adapter;
import com.example.student_placement.Adapters.Selected_Students_Adapter;
import com.example.student_placement.Adapters.Selected_Students_Adapter_std;
import com.example.student_placement.R;
import com.example.student_placement.classes.Notifications;
import com.example.student_placement.classes.Selected;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

public class Notifications_Student extends Fragment {
    DatabaseReference ref;
    RecyclerView Rc;
    Selected_Students_Adapter_std Rcdpt;
    List<Selected> datalist;
public Notifications_Student() {

    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_notifications__student, container, false);
        ref= FirebaseDatabase.getInstance().getReference().child("Selected");
        Rc=(RecyclerView) view.findViewById(R.id.Rcc_std);
        datalist=new ArrayList<>();
        Rc.setLayoutManager(new LinearLayoutManager(getActivity()));
        Rcdpt=new Selected_Students_Adapter_std(getActivity(),datalist);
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