package com.hi.romenticvideostatus;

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

    private EditText editTextFuelUsed, editTextDistance;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFuelResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFuelUsed = findViewById(R.id.editTextFuelUsed);
        editTextDistance = findViewById(R.id.editTextDistance);
        btnCalculate = findViewById(R.id.btnCalculateFuelPerKM);
        btnCopy = findViewById(R.id.btnCopyFuelPerKM);
        btnShare = findViewById(R.id.btnShareFuelPerKM);
        btnReset = findViewById(R.id.btnResetFuelPerKM);
        resultCard = findViewById(R.id.resultCardFuelPerKM);
        textFuelResult = findViewById(R.id.textFuelResult);

        resultCard.setVisibility(View.VISIBLE);
        textFuelResult.setText("Km per liter will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFuelPerKM();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateFuelPerKM() {
        String fuelStr = editTextFuelUsed.getText().toString().trim();
        String distStr = editTextDistance.getText().toString().trim();

        if (fuelStr.isEmpty() || distStr.isEmpty()) {
            Toast.makeText(this, "Enter both fuel used and distance.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fuel = Double.parseDouble(fuelStr);
            double distance = Double.parseDouble(distStr);

            if (fuel <= 0 || distance <= 0) {
                resultText = "Fuel and distance must be positive.";
            } else {
                double kmPerLiter = distance / fuel;
                resultText = "Km per Liter: " + String.format("%.2f", kmPerLiter);
            }
            textFuelResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textFuelResult.setText("Km per liter will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FuelPerKM Result", resultText);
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
        editTextFuelUsed.setText("");
        editTextDistance.setText("");
        resultText = "";
        textFuelResult.setText("Km per liter will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}