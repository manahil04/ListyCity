package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    Button addButton, deleteButton, confirmButton;
    EditText cityInput;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.addButton);
        deleteButton = findViewById(R.id.deleteButton);
        confirmButton = findViewById(R.id.confirmButton);
        cityInput = findViewById(R.id.cityInput);

        // Sample city data
        String[] cities = {
                "Karachi", "Lahore", "Islamabad", "Multan",
                "Hyderabad", "Rawalpindi", "Quetta", "Peshawar"
        };
        dataList = new ArrayList<>(Arrays.asList(cities));

        // Adapter setup
        cityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dataList
        );
        cityList.setAdapter(cityAdapter);
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Select city
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            cityList.setItemChecked(position, true);
        });

        // ADD button: show input + confirm, hide delete
        addButton.setOnClickListener(v -> {
            cityInput.setVisibility(View.VISIBLE);
            confirmButton.setVisibility(View.VISIBLE);
            deleteButton.setVisibility(View.GONE);
        });

        // CONFIRM button: add city
        confirmButton.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();
            if (!cityName.isEmpty()) {
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
            }
            // Reset input & buttons
            cityInput.setText("");
            cityInput.setVisibility(View.GONE);
            confirmButton.setVisibility(View.GONE);
            deleteButton.setVisibility(View.VISIBLE);
            cityList.clearChoices();
            selectedPosition = -1;
        });

        // DELETE button: remove selected city
        deleteButton.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                dataList.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();
                selectedPosition = -1;
                cityList.clearChoices();
            }
        });
    }
}
