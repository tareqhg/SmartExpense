package com.example.finalproject_smartexpense.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.adapters.ReportAdapter;
import com.example.finalproject_smartexpense.database.DatabaseHelper;
import com.example.finalproject_smartexpense.models.CategoryReport;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class ReportsActivity extends AppCompatActivity {

    RecyclerView recyclerReports;
    ReportAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerReports = findViewById(R.id.recyclerReports);
        recyclerReports.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadReports();
    }

    private void loadReports() {
        List<CategoryReport> list = db.getCategoryTotals();
        adapter = new ReportAdapter(this, list);
        recyclerReports.setAdapter(adapter);
    }
}
