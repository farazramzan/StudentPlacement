package com.example.student_placement.Adapters;



import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.student_placement.R;
import com.example.student_placement.classes.Company;
import com.example.student_placement.classes.Notifications;
import com.example.student_placement.classes.Selected;
import com.example.student_placement.fragments.Show_Company;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.List;
import java.util.Random;

public class Notification_Adapter extends RecyclerView.Adapter<Notification_Adapter.Viewholder> {
    private Context context;
    Intent intent;
    DatabaseReference ref,ref1;
    private List<Notifications> Data;
    AlertDialog.Builder alertDialog;
    Bundle bundle;
    Notifications det;
    public Notification_Adapter(Context context, List<Notifications> data) {
        this.context = context;
        Data = data;

    }


    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(parent.getContext());
        View view =layoutInflater.inflate(R.layout.notification_details,parent,false);
        return new Viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final Viewholder holder, int position) {
        det=Data.get(position);

        holder.text1.setText(" "+det.getStudent_Id());
        holder.text2.setText(" "+det.getMain_Notification());
        ref= FirebaseDatabase.getInstance().getReference().child("Selected");
        ref1=FirebaseDatabase.getInstance().getReference().child("Student");
        final Random random=new Random();

        holder.btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Selected selected=new Selected();
                final  String std_id=String.valueOf("selected"+random.nextInt(1000000));

                selected.setId(std_id);
                selected.setStudent_Id(holder.text1.getText().toString());
selected.setDesc("Your Request Has Been Approved Check Selected List");

                            ref.child(std_id).setValue(selected);
                            Toast.makeText(context, "Student Has been Selected ", Toast.LENGTH_SHORT).show();

            }
        });

    }
    @Override
    public int getItemCount() {

        return Data.size();
    }
    public class Viewholder extends RecyclerView.ViewHolder {
        Button btn_apply;
        TextView text1,text2;
        Button btn;
        EditText txt1,Student_ID;
        @SuppressLint("WrongViewCast")
        public Viewholder(@NonNull View itemView) {
            super(itemView);
            btn=(Button) itemView.findViewById(R.id.Approve);
            text1=(TextView) itemView.findViewById(R.id.Student_Id_notify);
            text2=(TextView)itemView.findViewById(R.id.Notifications_MSG);
        }
    }
}

