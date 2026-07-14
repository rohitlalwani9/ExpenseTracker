package com.example.expensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ViewFragment extends Fragment {
    RecyclerView recyclerView;
    ArrayList<Expense> list;
    DatabaseHelper db;
    ExpenseAdapter adapter;
    TextView total;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_view, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        total = view.findViewById(R.id.total);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        db = new DatabaseHelper(requireContext());
        list = new ArrayList<>();
        Cursor cursor = db.getAllExpense();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(new Expense(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                ));
            }
            cursor.close();
        }
        updateTotal();

        adapter = new ExpenseAdapter(getContext(), list, this::updateTotal);
        recyclerView.setAdapter(adapter);
        return view;
    }

    private void updateTotal() {
        Cursor totalAmountCursor = db.getTotalAmount();
        if (totalAmountCursor != null) {
            if (totalAmountCursor.moveToFirst()) {
                String sum = totalAmountCursor.getString(0);
                total.setText("Total: " + (sum != null ? sum : "0"));
            }
            totalAmountCursor.close();
        }
    }
}
