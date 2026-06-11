package com.mobil_odev;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mobil_odev.adapter.HistoryAdapter;
import com.mobil_odev.database.DatabaseHelper;

public class HistoryActivity
        extends AppCompatActivity {

    @Override
    protected void onCreate(
            Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_history);

        RecyclerView recyclerView =
                findViewById(
                        R.id.recyclerView);

        DatabaseHelper db =
                new DatabaseHelper(this);

        HistoryAdapter adapter =
                new HistoryAdapter(
                        db.getAllHistory());

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);
    }
}