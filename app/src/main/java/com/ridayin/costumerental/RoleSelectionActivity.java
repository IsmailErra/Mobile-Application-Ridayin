package com.ridayin.costumerental;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class RoleSelectionActivity extends AppCompatActivity {

    private MaterialCardView cardClient, cardAdmin;
    private Button btnContinue;
    private String selectedRole = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        cardClient = findViewById(R.id.cardClient);
        cardAdmin = findViewById(R.id.cardAdmin);
        btnContinue = findViewById(R.id.btnContinue);
        btnContinue.setEnabled(false); // Initially disabled
    }

    private void setupClickListeners() {
        cardClient.setOnClickListener(v -> selectRole("client"));
        cardAdmin.setOnClickListener(v -> selectRole("admin"));

        btnContinue.setOnClickListener(v -> continueToApp());
    }

    private void selectRole(String role) {
        selectedRole = role;

        // Reset both cards
        cardClient.setCardBackgroundColor(Color.WHITE);
        cardAdmin.setCardBackgroundColor(Color.WHITE);

        // Highlight selected card
        if (role.equals("client")) {
            cardClient.setCardBackgroundColor(getColor(R.color.light_blue));
        } else {
            cardAdmin.setCardBackgroundColor(getColor(R.color.light_gold));
        }

        btnContinue.setEnabled(true);
    }

    private void continueToApp() {
        if (selectedRole.isEmpty()) {
            Toast.makeText(this, "Please select a role", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save role preference
        saveRolePreference(selectedRole);

        // Navigate to appropriate screen based on role
        if (selectedRole.equals("client")) {
            Intent intent = new Intent(this, ClientHomeActivity.class);
            startActivity(intent);
            finish();
        } else {
            Intent intent = new Intent(this, AdminDashboardActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private void saveRolePreference(String role) {
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        prefs.edit().putString("user_role", role).apply();
    }
}