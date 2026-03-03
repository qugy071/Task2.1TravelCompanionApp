package com.example.task21p;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spCategory, spFrom, spTo;
    private EditText etValue;
    private Button btnConvert;
    private TextView tvResult;

    private final String[] categories = {"Currency", "Fuel & Distance", "Temperature"};

    private final String[] currencyUnits = {"USD", "AUD", "EUR", "JPY", "GBP"};
    private final String[] fuelDistanceUnits = {"mpg", "km/L", "Gallon(US)", "Liter", "Nautical Mile", "Kilometer"};
    private final String[] tempUnits = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spCategory = findViewById(R.id.spCategory);
        spFrom = findViewById(R.id.spFrom);
        spTo = findViewById(R.id.spTo);
        etValue = findViewById(R.id.etValue);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(categoryAdapter);

        setUnitSpinners(currencyUnits);

        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();

                if (selected.equals("Currency")) {
                    setUnitSpinners(currencyUnits);
                } else if (selected.equals("Fuel & Distance")) {
                    setUnitSpinners(fuelDistanceUnits);
                } else {
                    setUnitSpinners(tempUnits);
                }

                // Clear result when switching category (clean UX)
                tvResult.setText("Result will appear here");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        btnConvert.setOnClickListener(v -> {
            String inputText = etValue.getText().toString().trim();

            if (inputText.isEmpty()) {
                etValue.setError("Please enter a value");
                etValue.requestFocus();
                return;
            }

            double inputValue;
            try {
                inputValue = Double.parseDouble(inputText);
            } catch (Exception e) {
                etValue.setError("Please enter a valid number");
                etValue.requestFocus();
                return;
            }

            String category = spCategory.getSelectedItem().toString();
            String fromUnit = spFrom.getSelectedItem().toString();
            String toUnit = spTo.getSelectedItem().toString();

            if (fromUnit.equals(toUnit)) {
                tvResult.setText(String.format("No conversion needed.\nResult: %.2f %s", inputValue, toUnit));
                return;
            }

            // Negative rules (simple & user-friendly)
            if (!category.equals("Temperature") && inputValue < 0) {
                etValue.setError("Negative values are not allowed for this category");
                etValue.requestFocus();
                return;
            }

            if (category.equals("Currency")) {

                double converted = convertCurrency(inputValue, fromUnit, toUnit);
                tvResult.setText(String.format(
                        "Converted successfully!\n%.2f %s = %.2f %s",
                        inputValue, fromUnit, converted, toUnit
                ));

            } else if (category.equals("Temperature")) {

                double converted = convertTemperature(inputValue, fromUnit, toUnit);
                tvResult.setText(String.format(
                        "Converted successfully!\n%.2f %s = %.2f %s",
                        inputValue, fromUnit, converted, toUnit
                ));

            } else { // Fuel & Distance

                Double converted = convertFuelDistance(inputValue, fromUnit, toUnit);

                if (converted == null) {
                    tvResult.setText("Unsupported conversion pair.\nTip: choose matching units (e.g., mpg ↔ km/L).");
                } else {
                    tvResult.setText(String.format(
                            "Converted successfully!\n%.2f %s = %.2f %s",
                            inputValue, fromUnit, converted, toUnit
                    ));
                }
            }
        });
    }

    private void setUnitSpinners(String[] units) {
        ArrayAdapter<String> unitAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFrom.setAdapter(unitAdapter);
        spTo.setAdapter(unitAdapter);
    }

    // Currency conversion using fixed rates via USD
    private double convertCurrency(double amount, String from, String to) {
        double amountInUsd;

        switch (from) {
            case "USD": amountInUsd = amount; break;
            case "AUD": amountInUsd = amount / 1.55; break;
            case "EUR": amountInUsd = amount / 0.92; break;
            case "JPY": amountInUsd = amount / 148.50; break;
            case "GBP": amountInUsd = amount / 0.78; break;
            default: amountInUsd = amount;
        }

        switch (to) {
            case "USD": return amountInUsd;
            case "AUD": return amountInUsd * 1.55;
            case "EUR": return amountInUsd * 0.92;
            case "JPY": return amountInUsd * 148.50;
            case "GBP": return amountInUsd * 0.78;
            default: return amountInUsd;
        }
    }

    // Temperature conversion (required + extra for better UX)
    private double convertTemperature(double value, String from, String to) {
        if (from.equals("Celsius") && to.equals("Fahrenheit")) return (value * 1.8) + 32;
        if (from.equals("Fahrenheit") && to.equals("Celsius")) return (value - 32) / 1.8;
        if (from.equals("Celsius") && to.equals("Kelvin")) return value + 273.15;

        // Extra conversions (optional)
        if (from.equals("Kelvin") && to.equals("Celsius")) return value - 273.15;
        if (from.equals("Fahrenheit") && to.equals("Kelvin")) return ((value - 32) / 1.8) + 273.15;
        if (from.equals("Kelvin") && to.equals("Fahrenheit")) return ((value - 273.15) * 1.8) + 32;

        return value;
    }

    // Fuel & Distance conversion (returns null if not supported)
    private Double convertFuelDistance(double value, String from, String to) {
        // mpg <-> km/L
        if (from.equals("mpg") && to.equals("km/L")) return value * 0.425;
        if (from.equals("km/L") && to.equals("mpg")) return value / 0.425;

        // Gallon(US) <-> Liter
        if (from.equals("Gallon(US)") && to.equals("Liter")) return value * 3.785;
        if (from.equals("Liter") && to.equals("Gallon(US)")) return value / 3.785;

        // Nautical Mile <-> Kilometer
        if (from.equals("Nautical Mile") && to.equals("Kilometer")) return value * 1.852;
        if (from.equals("Kilometer") && to.equals("Nautical Mile")) return value / 1.852;

        return null;
    }
}
