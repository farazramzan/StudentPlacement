package com.example.student_placement.Adapters;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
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
import com.example.student_placement.fragments.Show_Company;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.List;
import java.util.Random;

public class Recycler_Adapter extends RecyclerView.Adapter<Recycler_Adapter.Viewholder> {
 private Context context;
    Intent intent;
    DatabaseReference ref,ref1;
    private List<Company> Data;
    AlertDialog.Builder alertDialog;
    Bundle bundle;
Company det;
    public Recycler_Adapter(Context context, List<Company> data) {
        this.context = context;
        Data = data;

    }


    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(parent.getContext());
        View view =layoutInflater.inflate(R.layout.companys_details,parent,false);
        return new Viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final Viewholder holder, int position) {
 det=Data.get(position);

        holder.text1.setText(" "+det.getCompany_Name());
        holder.text2.setText(" "+det.getCompany_Id());
        holder.text3.setText(" "+det.getJob_Description());
        holder.text4.setText(" "+det.getTpo_Id());



ref= FirebaseDatabase.getInstance().getReference().child("Notifications");
ref1=FirebaseDatabase.getInstance().getReference().child("Student");
final Random random=new Random();

 holder.btn_apply.setOnClickListener(new View.OnClickListener() {
     @Override
     public void onClick(View v) {
        final Notifications notifications=new Notifications();
      final  String not_id=String.valueOf("Notification"+random.nextInt(1000000));
notifications.setNotification_Id(not_id);
notifications.setMain_Notification(holder.Student_ID.getText().toString()+" has Applied for "+holder.text2.getText().toString());
notifications.setTpo_Id(holder.text4.getText().toString());
notifications.setStudent_Id(holder.Student_ID.getText().toString());
ref1.addValueEventListener(new ValueEventListener() {
    @Override
    public void onDataChange(@NonNull DataSnapshot snapshot) {
        if(snapshot.child(notifications.getStudent_Id()).exists()){
            ref.child(not_id).setValue(notifications);
            Toast.makeText(context, "Request Sended From "+holder.Student_ID.getText().toString()+" to Company", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(context, "Please Enter Valid Student Id", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onCancelled(@NonNull DatabaseError error) {

    }
});

     }
 });

    }
    @Override
    public int getItemCount() {

        return Data.size();
    }
    public class Viewholder extends RecyclerView.ViewHolder {
        Button btn_apply;
        TextView text1,text2,text3,text4;
        Button btn;
        EditText txt1,Student_ID;
        @SuppressLint("WrongViewCast")
        public Viewholder(@NonNull View itemView) {
            super(itemView);
//            txt1=(EditText) itemView.findViewById(R.id.show_id);
            btn=(Button) itemView.findViewById(R.id.Apply);
            text1=(TextView) itemView.findViewById(R.id.Company_Name);
            text2=(TextView)itemView.findViewById(R.id.Tpo_id_details);
            text3=(TextView) itemView.findViewById(R.id.Jobs_Description);
            text4=(TextView) itemView.findViewById(R.id.Date_list);
Student_ID=(EditText) itemView.findViewById(R.id.Student_Id_rc);
            btn_apply=(Button) itemView.findViewById(R.id.Apply);
        }
    }
}
