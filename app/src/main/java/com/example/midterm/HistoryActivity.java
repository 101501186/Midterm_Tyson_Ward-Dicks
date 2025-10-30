// Tyson Ward-Dicks
// 101501186
// Midterm

package com.example.midterm;


import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    Button backButton;
    ListView historyListView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);


        //views
        backButton = findViewById(R.id.backButton);
        historyListView = findViewById(R.id.historyListView);

        //Back button
        backButton.setOnClickListener(v -> finish());


        //populate the ListView with previously generated numbers
        ArrayList<Integer> generatedNumbers = MainActivity.generatedNumbers;
        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, generatedNumbers);
        historyListView.setAdapter(adapter);



    }
}