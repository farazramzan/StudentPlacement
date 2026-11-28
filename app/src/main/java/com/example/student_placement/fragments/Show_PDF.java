package com.example.student_placement.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.student_placement.R;
import com.github.barteksc.pdfviewer.PDFView;


public class Show_PDF extends Fragment {
PDFView pdfView;

    public Show_PDF() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_show__p_d, container, false);
pdfView=view.findViewById(R.id.pdf_view);
pdfView.fromAsset("students.pdf").load();
        return view;
    }
}