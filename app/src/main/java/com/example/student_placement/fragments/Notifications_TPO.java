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
import com.example.student_placement.Adapters.Recycler_Adapter;
import com.example.student_placement.R;
import com.example.student_placement.classes.Company;
import com.example.student_placement.classes.Notifications;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;


public class Notifications_TPO extends Fragment {
    DatabaseReference ref;
    ListView listview;
    ArrayList<Notifications> datalist;
    Notification_Adapter Rcdpt;
    ArrayAdapter adpt;
RecyclerView Rc;
    public Notifications_TPO() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notifications__t_p_o, container, false);
        ref= FirebaseDatabase.getInstance().getReference().child("Notifications");
        Rc=(RecyclerView) view.findViewById(R.id.Rc1);
        datalist=new ArrayList<>();
        Rc.setLayoutManager(new LinearLayoutManager(getActivity()));
        Rcdpt=new Notification_Adapter(getActivity(),datalist);
        Rc.setAdapter(Rcdpt);
        ref.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                Notifications N=snapshot.getValue(Notifications.class);
                datalist.add(N);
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
return  view;
    }

}