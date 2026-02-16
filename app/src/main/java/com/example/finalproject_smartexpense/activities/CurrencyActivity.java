package com.example.finalproject_smartexpense.activities;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject_smartexpense.R;
import com.example.finalproject_smartexpense.network.ApiClient;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONObject;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CurrencyActivity extends AppCompatActivity {

    EditText etUsd;
    Spinner spinnerCurrency;
    Button btnConvert;
    TextView tvResult, tvRateInfo;
    ProgressBar progress;

    ExecutorService executor;
    Handler handler;

    // API ثابت: USD base
    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/USD";

    // عملات نقترحها
    private final String[] currencies = {"SAR", "EUR", "ILS", "JOD", "EGP", "AED"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_currency);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        etUsd = findViewById(R.id.etUsd);
        spinnerCurrency = findViewById(R.id.spinnerCurrency);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);
        tvRateInfo = findViewById(R.id.tvRateInfo);
        progress = findViewById(R.id.progress);

        ArrayAdapter<String> spAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                currencies
        );
        spinnerCurrency.setAdapter(spAdapter);

        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());

        btnConvert.setOnClickListener(v -> convert());
    }

    private void convert() {
        String usdStr = etUsd.getText().toString().trim();
        if (usdStr.isEmpty()) {
            Toast.makeText(this, "Enter USD amount", Toast.LENGTH_SHORT).show();
            return;
        }

        double usd;
        try {
            usd = Double.parseDouble(usdStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            return;
        }

        String target = spinnerCurrency.getSelectedItem().toString();

        progress.setVisibility(View.VISIBLE);
        btnConvert.setEnabled(false);
        tvResult.setText("Loading...");
        tvRateInfo.setText("");

        executor.execute(() -> {
            try {
                // 1) Fetch JSON
                JSONObject json = ApiClient.getJsonFromUrl(API_URL);

                // 2) Parse
                JSONObject rates = json.getJSONObject("rates");
                double rate = rates.getDouble(target);

                double converted = usd * rate;

                // 3) Update UI
                handler.post(() -> {
                    progress.setVisibility(View.GONE);
                    btnConvert.setEnabled(true);
                    tvResult.setText(String.format("%.2f USD = %.2f %s", usd, converted, target));
                    tvRateInfo.setText(String.format("Rate: 1 USD = %.4f %s", rate, target));
                });

            } catch (Exception e) {
                handler.post(() -> {
                    progress.setVisibility(View.GONE);
                    btnConvert.setEnabled(true);
                    tvResult.setText("Error");
                    Toast.makeText(CurrencyActivity.this, "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) executor.shutdownNow();
    }
}
