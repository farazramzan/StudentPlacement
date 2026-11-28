package com.example.student_placement.Adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.student_placement.R;
import com.example.student_placement.classes.Selected;
import com.google.firebase.database.DatabaseReference;

import java.util.List;

public class Selected_Students_Adapter_std extends RecyclerView.Adapter<Selected_Students_Adapter_std.Viewholder> {
    private Context context;
    Intent intent;
    DatabaseReference ref,ref1;
    private List<Selected> Data;
    AlertDialog.Builder alertDialog;
    Bundle bundle;
    Selected det;
    public Selected_Students_Adapter_std(Context context, List<Selected> data) {
        this.context = context;
        Data = data;

    }


    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(parent.getContext());
        View view =layoutInflater.inflate(R.layout.show_selected_students_std,parent,false);
        return new Viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final Viewholder holder, int position) {
        det=Data.get(position);
        holder.text1.setText(" "+det.getDesc().toString());

    }
    @Override
    public int getItemCount() {

        return Data.size();
    }
    public class Viewholder extends RecyclerView.ViewHolder {
        TextView text1;
        public Viewholder(@NonNull View itemView) {
            super(itemView);
            text1=(TextView) itemView.findViewById(R.id.Selectd_Students_id);
        }
    }
}
