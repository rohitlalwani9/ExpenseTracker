package com.example.expensetracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class Addfragment extends Fragment {
    Button btn;
    EditText title, amount, category;
    DatePicker datePicker;
    DatabaseHelper db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add, container, false);
        title = view.findViewById(R.id.etTitle);
        amount = view.findViewById(R.id.etAmount);
        category = view.findViewById(R.id.etCategory);
        datePicker = view.findViewById(R.id.datePicker);
        db = new DatabaseHelper(requireContext());
        btn = view.findViewById(R.id.btn);
        btn.setOnClickListener(v -> {
            String t = title.getText().toString();
            String a = amount.getText().toString();
            String c = category.getText().toString();
            String d = String.format(Locale.getDefault(), "%02d/%02d/%d",
                    datePicker.getDayOfMonth(), datePicker.getMonth() + 1, datePicker.getYear());
A
            if (db.insertExpense(t, a, c, d)) {
                Toast.makeText(requireContext(), "Data Saved", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(requireContext(), "Failed to Save", Toast.LENGTH_LONG).show();
            }
        });
        return view;
    }
}
