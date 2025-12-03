package com.ridayin.costumerental;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ViewReservationsActivity extends AppCompatActivity {

    private RecyclerView rvReservations;
    private ReservationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_reservations);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvReservations = findViewById(R.id.rvReservations);
        rvReservations.setLayoutManager(new LinearLayoutManager(this));

        // Create dummy data for now
        ArrayList<Reservation> reservations = new ArrayList<>();
        reservations.add(new Reservation("Traditional Caftan", "John Doe", "May 20, 2024", "May 22, 2024", "Completed"));
        reservations.add(new Reservation("Modern Takchita", "Jane Smith", "June 5, 2024", "June 8, 2024", "Active"));
        reservations.add(new Reservation("Wedding Gandoura", "Emily White", "July 1, 2024", "July 5, 2024", "Upcoming"));

        adapter = new ReservationAdapter(reservations);
        rvReservations.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}