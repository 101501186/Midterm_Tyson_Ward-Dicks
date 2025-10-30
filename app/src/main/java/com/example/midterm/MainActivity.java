// Tyson Ward-Dicks
// 101501186
// Midterm


package com.example.midterm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText numberInput;
    Button generateButton, historyButton, clearAllButton;
    ListView listView;
    ArrayAdapter<String> adapter;
    ArrayList<String> multiplicationList = new ArrayList<>();


    public static ArrayList<Integer> generatedNumbers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //views
        numberInput = findViewById(R.id.numberInput);
        generateButton = findViewById(R.id.generateButton);
        historyButton = findViewById(R.id.historyButton);
        clearAllButton = findViewById(R.id.clearAllButton);
        listView = findViewById(R.id.listView);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, multiplicationList);
        listView.setAdapter(adapter);

        generateButton.setOnClickListener(v -> generateTable());


        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        // Bonus -- delete a row
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String item = multiplicationList.get(position);
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Delete Row")
                    .setMessage("Do you want to delete: " + item + "?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        multiplicationList.remove(position);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "Deleted: " + item, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        //Clear all of the rows
        clearAllButton.setOnClickListener(v -> {

            if (multiplicationList.isEmpty()) {
                Toast.makeText(MainActivity.this, "Nothing to clear", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Clear All")
                    .setMessage("Are you sure you want to clear all rows?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        multiplicationList.clear();
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "All rows cleared", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }


    private void generateTable() {
        String input = numberInput.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        int number = Integer.parseInt(input);
        multiplicationList.clear();
        for (int i = 1; i <= 10; i++) {
            multiplicationList.add(number + " × " + i + " = " + (number * i));
        }
        adapter.notifyDataSetChanged();

        if (!generatedNumbers.contains(number)) {
            generatedNumbers.add(number);
        }
    }
}
