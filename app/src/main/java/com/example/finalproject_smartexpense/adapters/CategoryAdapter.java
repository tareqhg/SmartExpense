package com.example.finalproject_smartexpense.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.models.Category;

import java.util.List;

public class CategoryAdapter extends ArrayAdapter<Category> {

    public CategoryAdapter(@NonNull Context context, @NonNull List<Category> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_category, parent, false);
        }

        Category category = getItem(position);

        ImageView imgIcon = convertView.findViewById(R.id.imgIcon);
        TextView tvName = convertView.findViewById(R.id.tvName);

        if (category != null) {
            tvName.setText(category.getName());
            imgIcon.setImageResource(category.getIconResId());
        }

        return convertView;
    }
}
