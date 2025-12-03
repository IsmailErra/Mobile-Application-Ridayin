package com.ridayin.costumerental;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class ClientHomeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private ClientPagerAdapter pagerAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_home);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        initializeViews();
        setupViewPager();
        setupTabLayout();
        setupBottomNavigation();
        setupClickListeners();
    }

    private void initializeViews() {
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
    }

    private void setupViewPager() {
        pagerAdapter = new ClientPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);
    }

    private void setupTabLayout() {
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("All"); break;
                case 1: tab.setText("Costumes"); break;
                case 2: tab.setText("Caftans"); break;
                case 3: tab.setText("Vocation"); break;
            }
        }).attach();
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                // Already on home screen
                return true;
            } else if (itemId == R.id.nav_reservations) {
                Intent intent = new Intent(ClientHomeActivity.this, ViewReservationsActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_profile) {
                Intent intent = new Intent(ClientHomeActivity.this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }

    private void setupClickListeners() {
        ImageView btnFilter = findViewById(R.id.btnFilter);
        btnFilter.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(ClientHomeActivity.this, v);
            popup.getMenuInflater().inflate(R.menu.filter_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.filter_price_low_high) {
                    Toast.makeText(ClientHomeActivity.this, "Filter by Price: Low to High", Toast.LENGTH_SHORT).show();
                    // Implement filter logic
                    return true;
                } else if (itemId == R.id.filter_price_high_low) {
                    Toast.makeText(ClientHomeActivity.this, "Filter by Price: High to Low", Toast.LENGTH_SHORT).show();
                    // Implement filter logic
                    return true;
                } else if (itemId == R.id.filter_available) {
                    Toast.makeText(ClientHomeActivity.this, "Filter by Availability", Toast.LENGTH_SHORT).show();
                    // Implement filter logic
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }
}