package com.example.finalproject_smartexpense.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.models.CategoryReport;

import java.util.List;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ReportViewHolder> {

    private Context context;
    private List<CategoryReport> list;

    public ReportAdapter(Context context, List<CategoryReport> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_report, parent, false);
        return new ReportViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        CategoryReport item = list.get(position);
        holder.tvCategory.setText(item.getCategory());
        holder.tvTotal.setText(item.getTotal() + " $");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ReportViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvTotal;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvTotal = itemView.findViewById(R.id.tvTotal);
        }
    }
}
