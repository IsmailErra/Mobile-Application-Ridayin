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

public class EditCostumeActivity extends AppCompatActivity {

    private EditText etCostumeName, etPrice;
    private Button btnSaveChanges, btnAddImage;
    private RecyclerView rvImages;
    private ImageAdapter imageAdapter;
    private ArrayList<Integer> images = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_costume);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initializeViews();
        loadCostumeDetails();
        setupClickListeners();
        setupRecyclerView();
    }

    private void initializeViews() {
        etCostumeName = findViewById(R.id.etCostumeName);
        etPrice = findViewById(R.id.etPrice);
        btnSaveChanges = findViewById(R.id.btnSaveChanges);
        btnAddImage = findViewById(R.id.btnAddImage);
        rvImages = findViewById(R.id.rvImages);
    }

    private void loadCostumeDetails() {
        String name = getIntent().getStringExtra("name");
        double price = getIntent().getDoubleExtra("price", 0.0);

        etCostumeName.setText(name);
        etPrice.setText(String.valueOf(price));
        
        // Simulate loading existing images
        images.add(R.drawable.placeholder_image);
        images.add(R.drawable.placeholder_image);
    }

    private void setupClickListeners() {
        btnSaveChanges.setOnClickListener(v -> {
            Toast.makeText(this, "Changes saved!", Toast.LENGTH_SHORT).show();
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