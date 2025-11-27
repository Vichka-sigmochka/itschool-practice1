package com.vdokuchaeva.practice1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView countText;
    private Button plushButton, minesButton, resetButton;
    private ListView historyList;

    private int count = 0;
    private ArrayList<String> history = new ArrayList<>();
    private ArrayAdapter<String> historyAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("count", 0);
            history = savedInstanceState.getStringArrayList("history");

        }

        updateCounterText();
        setupHistoryAdapter();
        setupClickListeners();
    }

    private void initViews() {
        countText = findViewById(R.id.countText);
        plushButton = findViewById(R.id.plushButton);
        minesButton = findViewById(R.id.minesButton);
        resetButton = findViewById(R.id.resetButton);
        historyList = findViewById(R.id.historyList);
    }

    private void setupHistoryAdapter() {
        historyAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, history);
        historyList.setAdapter(historyAdapter);
    }

    private void setupClickListeners() {
        plushButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                updateCounterText();
                addToHistory("Увеличено", count - 1, count);
            }
        });

        minesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count--;
                updateCounterText();
                addToHistory("Уменьшено", count + 1, count);
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int last = count;
                count = 0;
                updateCounterText();
                addToHistory("Сброшено", last, 0);
            }
        });
    }

    private void updateCounterText() {
        countText.setText(String.valueOf(count));
    }

    private void addToHistory(String operation, int oldValue, int newValue) {
        String timeStamp = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                .format(new Date());
        String historyEntry = String.format("%s - %s с %d до %d", timeStamp, operation, oldValue, newValue);
        history.add(0, historyEntry);
        historyAdapter.notifyDataSetChanged();

    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("count", count);
        outState.putStringArrayList("history", history);
    }
}