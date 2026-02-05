package com.techword.mgtrex;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextRequiredSleep, editTextActualSleep;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSleepDebtMiniResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextRequiredSleep = findViewById(R.id.editTextRequiredSleep);
        editTextActualSleep = findViewById(R.id.editTextActualSleep);
        btnCalculate = findViewById(R.id.btnCalculateSleepDebtMini);
        btnCopy = findViewById(R.id.btnCopySleepDebtMini);
        btnShare = findViewById(R.id.btnShareSleepDebtMini);
        btnReset = findViewById(R.id.btnResetSleepDebtMini);
        resultCard = findViewById(R.id.resultCardSleepDebtMini);
        textSleepDebtMiniResult = findViewById(R.id.textSleepDebtMiniResult);

        resultCard.setVisibility(View.VISIBLE);
        textSleepDebtMiniResult.setText("Sleep debt will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSleepDebt();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSleepDebt() {
        String requiredStr = editTextRequiredSleep.getText().toString().trim();
        String actualStr = editTextActualSleep.getText().toString().trim();

        if (requiredStr.isEmpty() || actualStr.isEmpty()) {
            Toast.makeText(this, "Enter required and actual sleep.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double required = Double.parseDouble(requiredStr);
            double actual = Double.parseDouble(actualStr);

            if (required < 0 || actual < 0) {
                resultText = "Values must be positive.";
            } else {
                double debt = required - actual;
                if (debt <= 0) {
                    resultText = "No sleep debt! You met or exceeded your required sleep.";
                } else {
                    resultText = "Sleep Debt: " + String.format("%.2f", debt) + " hrs";
                }
            }
            textSleepDebtMiniResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textSleepDebtMiniResult.setText("Sleep debt will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SleepDebtMini Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextRequiredSleep.setText("");
        editTextActualSleep.setText("");
        resultText = "";
        textSleepDebtMiniResult.setText("Sleep debt will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}