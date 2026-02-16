package com.example.finalproject_smartexpense.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.database.DatabaseHelper;
import com.example.finalproject_smartexpense.models.Expense;
import com.example.finalproject_smartexpense.firebase.FirebaseHelper;

import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    private static final int REQ_CATEGORY = 1001;

    EditText etTitle, etAmount;
    TextView tvCategory, tvDate;
    Button btnPickCategory, btnPickDate, btnSave;

    String selectedCategory = "";
    String selectedDate = "";

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        db = new DatabaseHelper(this);

        etTitle = findViewById(R.id.etTitle);
        etAmount = findViewById(R.id.etAmount);
        tvCategory = findViewById(R.id.tvCategory);
        tvDate = findViewById(R.id.tvDate);
        btnPickCategory = findViewById(R.id.btnPickCategory);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnSave = findViewById(R.id.btnSave);

        // default date = اليوم
        Calendar c = Calendar.getInstance();
        selectedDate = String.format(Locale.US, "%04d-%02d-%02d",
                c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH));
        tvDate.setText(selectedDate);

        btnPickCategory.setOnClickListener(v -> {
            Intent intent = new Intent(AddExpenseActivity.this, CategoryActivity.class);
            startActivityForResult(intent, REQ_CATEGORY);
        });

        btnPickDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveExpense());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                    tvDate.setText(selectedDate);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }

    private void saveExpense() {

        String title = etTitle.getText().toString().trim();
        String amountStr = etAmount.getText().toString().trim();

        if (title.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter title and amount", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedCategory.isEmpty()) {
            Toast.makeText(this, "Please select category", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1) حفظ محلي SQLite
        Expense expense = new Expense(title, amount, selectedCategory, selectedDate);
        db.insertExpense(expense);

        // 2) مزامنة تلقائية إلى Firestore
        FirebaseHelper.addExpenseToCloud(expense, new FirebaseHelper.Callback() {
            @Override
            public void onSuccess() {
                Toast.makeText(AddExpenseActivity.this, "Saved & Synced ✅", Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onFailure(String error) {
                // حتى لو فشل Firestore، SQLite محفوظ
                Toast.makeText(AddExpenseActivity.this, "Saved locally ✅ (Cloud failed)", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_CATEGORY && resultCode == RESULT_OK && data != null) {
            selectedCategory = data.getStringExtra("category");
            tvCategory.setText(selectedCategory);
        }
    }
}
