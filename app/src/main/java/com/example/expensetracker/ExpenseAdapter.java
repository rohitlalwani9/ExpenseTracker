package com.example.expensetracker;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {
    Context context;
    ArrayList<Expense> list;
    DatabaseHelper db;
    OnDeleteListener deleteListener;

    public interface OnDeleteListener {
        void onDelete();
    }

    public ExpenseAdapter(Context context, ArrayList<Expense> list, OnDeleteListener deleteListener) {
        this.context = context;
        this.list = list;
        this.db = new DatabaseHelper(context);
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.expense_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Expense expense = list.get(position);
        holder.title.setText(expense.getTitle());
        holder.amount.setText(expense.getAmount());
        holder.date.setText(expense.getDate());

        holder.itemView.setOnLongClickListener(view -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                int id = list.get(pos).getId();
                int result = db.deleteExpense(id);
                Log.d("database", "Deleting ID: " + id + ", Result: " + result);
                if (result > 0) {
                    list.remove(pos);
                    notifyItemRemoved(pos);
                    notifyItemRangeChanged(pos, list.size());
                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                    if (deleteListener != null) {
                        deleteListener.onDelete();
                    }
                } else {
                    Toast.makeText(context, "Could not delete from database", Toast.LENGTH_LONG).show();
                }
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, amount, date;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            amount = itemView.findViewById(R.id.tvAmount);
            date = itemView.findViewById(R.id.tvDate);
        }
    }
}
