package com.example.finalproject_smartexpense.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.adapters.ExpenseAdapter;
import com.example.finalproject_smartexpense.database.DatabaseHelper;
import com.example.finalproject_smartexpense.models.Expense;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class ExpenseListActivity extends AppCompatActivity {

    RecyclerView recyclerExpenses;
    ExpenseAdapter adapter;
    DatabaseHelper db;
    List<Expense> expenseList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense_list);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerExpenses = findViewById(R.id.recyclerExpenses);

        db = new DatabaseHelper(this);

        recyclerExpenses.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadExpenses();
    }

    private void loadExpenses() {
        expenseList = db.getAllExpenses();
        adapter = new ExpenseAdapter(this, expenseList);
        recyclerExpenses.setAdapter(adapter);
    }
}
