package com.ridayin.costumerental;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AddCostumeActivity extends AppCompatActivity {

    private EditText etCostumeName, etPrice;
    private Button btnAddCostume, btnAddImage;
    private RecyclerView rvImages;
    private ImageAdapter imageAdapter;
    private ArrayList<Integer> images = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_costume);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initializeViews();
        setupClickListeners();
        setupRecyclerView();
    }

    private void initializeViews() {
        etCostumeName = findViewById(R.id.etCostumeName);
        etPrice = findViewById(R.id.etPrice);
        btnAddCostume = findViewById(R.id.btnAddCostume);
        btnAddImage = findViewById(R.id.btnAddImage);
        rvImages = findViewById(R.id.rvImages);
    }

    private void setupClickListeners() {
        btnAddCostume.setOnClickListener(v -> {
            // For now, just show a toast
            Toast.makeText(this, "Costume added!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnAddImage.setOnClickListener(v -> {
            // Simulate adding an image
            images.add(R.drawable.placeholder_image);
            imageAdapter.notifyDataSetChanged();
        });
    }

    private void setupRecyclerView() {
        rvImages.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        imageAdapter = new ImageAdapter(images);
        rvImages.setAdapter(imageAdapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}