package com.example.finalproject_smartexpense.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.adapters.CategoryAdapter;
import com.example.finalproject_smartexpense.models.Category;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    ListView listCategories;
    List<Category> categoryList = new ArrayList<>();
    CategoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        listCategories = findViewById(R.id.listCategories);

        // Categories (ممكن تزيدها)
        categoryList.add(new Category("Food", android.R.drawable.ic_menu_crop));
        categoryList.add(new Category("Transport", android.R.drawable.ic_menu_directions));
        categoryList.add(new Category("Shopping", android.R.drawable.ic_menu_agenda));
        categoryList.add(new Category("Bills", android.R.drawable.ic_menu_manage));
        categoryList.add(new Category("Health", android.R.drawable.ic_menu_help));
        categoryList.add(new Category("Entertainment", android.R.drawable.ic_menu_slideshow));

        adapter = new CategoryAdapter(this, categoryList);
        listCategories.setAdapter(adapter);

        // عند الضغط يرجع النتيجة
        listCategories.setOnItemClickListener((parent, view, position, id) -> {
            Category selected = categoryList.get(position);

            Intent result = new Intent();
            result.putExtra("category", selected.getName());
            setResult(RESULT_OK, result);
            finish();
        });
    }
}
