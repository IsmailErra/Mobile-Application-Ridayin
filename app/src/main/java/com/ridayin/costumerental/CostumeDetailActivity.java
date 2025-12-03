package com.ridayin.costumerental;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class CostumeDetailActivity extends AppCompatActivity {

    private TextView tvCostumeName, tvCostumeDescription, tvCostumePrice, tvAvailability;
    private Button btnBookNow;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_costume_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        initializeViews();
        loadCostumeDetails();
        setupImageGallery();
        setupClickListeners();
    }

    private void initializeViews() {
        tvCostumeName = findViewById(R.id.tvCostumeName);
        tvCostumeDescription = findViewById(R.id.tvCostumeDescription);
        tvCostumePrice = findViewById(R.id.tvCostumePrice);
        tvAvailability = findViewById(R.id.tvAvailability);
        btnBookNow = findViewById(R.id.btnBookNow);
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);
    }

    private void loadCostumeDetails() {
        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        double price = getIntent().getDoubleExtra("price", 0.0);
        boolean isAvailable = getIntent().getBooleanExtra("isAvailable", false);

        tvCostumeName.setText(name);
        tvCostumeDescription.setText(description);
        tvCostumePrice.setText(String.format("Price: %.2f MAD/day", price));

        if (isAvailable) {
            tvAvailability.setText("Available");
            tvAvailability.setBackgroundResource(R.color.light_green);
        } else {
            tvAvailability.setText("Not Available");
            tvAvailability.setBackgroundResource(R.color.error_red);
        }
    }

    private void setupImageGallery() {
        ArrayList<Integer> images = new ArrayList<>();
        images.add(R.drawable.placeholder_image);
        images.add(R.drawable.placeholder_image);
        images.add(R.drawable.placeholder_image);

        ImageAdapter adapter = new ImageAdapter(images);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {}).attach();
    }

    private void setupClickListeners() {
        btnBookNow.setOnClickListener(v -> {
            Toast.makeText(this, "Costume booked successfully!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}