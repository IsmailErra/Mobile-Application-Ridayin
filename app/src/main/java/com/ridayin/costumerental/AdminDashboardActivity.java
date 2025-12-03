package com.ridayin.costumerental;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class AdminDashboardActivity extends AppCompatActivity {

    private CardView cardManageCostumes, cardViewReservations, cardAddCostume;
    private TextView tvTotalCostumes, tvTotalReservations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        initializeViews();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeViews() {
        cardManageCostumes = findViewById(R.id.cardManageCostumes);
        cardViewReservations = findViewById(R.id.cardViewReservations);
        cardAddCostume = findViewById(R.id.cardAddCostume);
        tvTotalCostumes = findViewById(R.id.tvTotalCostumes);
        tvTotalReservations = findViewById(R.id.tvTotalReservations);
    }

    private void setupClickListeners() {
        cardManageCostumes.setOnClickListener(v -> {
            Intent intent = new Intent(this, ManageCostumesActivity.class);
            startActivity(intent);
        });

        cardViewReservations.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewReservationsActivity.class);
            startActivity(intent);
        });

        cardAddCostume.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddCostumeActivity.class);
            startActivity(intent);
        });
    }

    private void loadDashboardData() {
        // Simulate loading data
        tvTotalCostumes.setText("24");
        tvTotalReservations.setText("15");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.admin_dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_profile) {
            Intent intent = new Intent(this, AdminProfileActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}