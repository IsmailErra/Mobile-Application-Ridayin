package com.ridayin.costumerental;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ManageCostumesActivity extends AppCompatActivity {

    private RecyclerView rvCostumes;
    private ManageCostumeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_costumes);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvCostumes = findViewById(R.id.rvCostumes);
        rvCostumes.setLayoutManager(new LinearLayoutManager(this));

        // Create dummy data for now
        ArrayList<Costume> costumes = new ArrayList<>();
        costumes.add(new Costume("Traditional Caftan", 25.00, true));
        costumes.add(new Costume("Modern Takchita", 45.00, false));
        costumes.add(new Costume("Wedding Gandoura", 60.00, true));

        adapter = new ManageCostumeAdapter(costumes);
        rvCostumes.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}