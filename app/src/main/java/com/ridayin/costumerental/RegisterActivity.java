package com.ridayin.costumerental;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPhone, etPassword, etConfirmPassword;
    private TextView tvError, tvLogin;
    private Button btnRegister;
    private ImageView ivLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        tvError = findViewById(R.id.tvError);
        tvLogin = findViewById(R.id.tvLogin);
        btnRegister = findViewById(R.id.btnRegister);
        ivLogo = findViewById(R.id.ivLogo);
    }

    private void setupClickListeners() {
        btnRegister.setOnClickListener(v -> attemptRegistration());

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void attemptRegistration() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (!validateInputs(fullName, email, phone, password, confirmPassword)) {
            return;
        }

        // Simulate registration
        registerUser();
    }

    private boolean validateInputs(String fullName, String email, String phone,
                                   String password, String confirmPassword) {
        if (TextUtils.isEmpty(fullName)) {
            showError("Please enter your full name");
            return false;
        }

        if (TextUtils.isEmpty(email)) {
            showError("Please enter your email");
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showError(getString(R.string.invalid_email));
            return false;
        }

        if (TextUtils.isEmpty(phone)) {
            showError("Please enter your phone number");
            return false;
        }

        if (TextUtils.isEmpty(password)) {
            showError("Please enter your password");
            return false;
        }

        if (password.length() < 6) {
            showError(getString(R.string.password_too_short));
            return false;
        }

        if (!password.equals(confirmPassword)) {
            showError(getString(R.string.passwords_dont_match));
            return false;
        }

        return true;
    }

    private void registerUser() {
        // Simulate registration process
        hideError();
        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();

        // Go to role selection after registration
        Intent intent = new Intent(RegisterActivity.this, RoleSelectionActivity.class);
        startActivity(intent);
        finish();
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(TextView.VISIBLE);
    }

    private void hideError() {
        tvError.setVisibility(TextView.GONE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}