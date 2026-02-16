package com.example.finalproject_smartexpense.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.database.DatabaseHelper;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    TextView tvTotal;
    Button btnAddExpense, btnExpenseList, btnCategories, btnReports, btnCurrency, btnLogout;

    DatabaseHelper db;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        mAuth = FirebaseAuth.getInstance();
        db = new DatabaseHelper(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvTotal = findViewById(R.id.tvTotal);

        btnAddExpense = findViewById(R.id.btnAddExpense);
        btnExpenseList = findViewById(R.id.btnExpenseList);
        btnCategories = findViewById(R.id.btnCategories);
        btnReports = findViewById(R.id.btnReports);
        btnCurrency = findViewById(R.id.btnCurrency);
        btnLogout = findViewById(R.id.btnLogout);

        btnAddExpense.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, AddExpenseActivity.class)));

        btnExpenseList.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ExpenseListActivity.class)));

        btnCategories.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CategoryActivity.class)));

        btnReports.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ReportsActivity.class)));

        btnCurrency.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CurrencyActivity.class)));

        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTotalExpenses();
    }

    private void loadTotalExpenses() {
        double total = db.getTotalExpenses();
        tvTotal.setText(total + " $");
    }
}
