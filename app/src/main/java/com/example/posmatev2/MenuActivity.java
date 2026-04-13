package com.example.posmatev2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {

    Button sales, orders, inventory, employees, audit, settings;
    Button btnLogout, btnTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        initViews();

        SharedPreferences prefs = getSharedPreferences("POS_PREFS", MODE_PRIVATE);
        String role = getIntent().getStringExtra("ROLE");

        if (role != null) {
            // Save the role if it was passed in the intent
            prefs.edit().putString("CURRENT_ROLE", role).apply();
        } else {
            // Retrieve the saved role if the intent was empty (e.g., returning from Inventory)
            role = prefs.getString("CURRENT_ROLE", "");
        }

        setupRoleVisibility(role);

        // Logout functionality
        btnLogout.setOnClickListener(v -> {
            prefs.edit().remove("CURRENT_ROLE").apply(); // Clear role on logout
            Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        inventory.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, InventoryActivity.class);
            startActivity(intent);
        });

        sales.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, SalesActivity.class);
            startActivity(intent);
        });

        orders.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, OrdersActivity.class);
            startActivity(intent);
        });

        employees.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, EmployeeAcitivity.class);
            startActivity(intent);
        });

        settings.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    private void setupRoleVisibility(String role) {
        if (role == null) role = "";
        
        Toast.makeText(this, "Logged in as: " + role, Toast.LENGTH_SHORT).show();

        // Reset all to visible first
        sales.setVisibility(View.VISIBLE);
        orders.setVisibility(View.VISIBLE);
        inventory.setVisibility(View.VISIBLE);
        employees.setVisibility(View.VISIBLE);
        audit.setVisibility(View.VISIBLE);
        settings.setVisibility(View.VISIBLE);

        if (role.equalsIgnoreCase("sales")) {
            inventory.setVisibility(View.GONE);
            employees.setVisibility(View.GONE);
            audit.setVisibility(View.GONE);
            settings.setVisibility(View.GONE);
        }
        else if (role.equalsIgnoreCase("inventory")) {
            sales.setVisibility(View.GONE);
            orders.setVisibility(View.GONE);
            employees.setVisibility(View.GONE);
            audit.setVisibility(View.GONE);
        }
        else if (role.equalsIgnoreCase("admin") || role.equalsIgnoreCase("manager")) {
            // Show all buttons
        }
        else {
            // Unknown role: Hide everything except Logout
            sales.setVisibility(View.GONE);
            orders.setVisibility(View.GONE);
            inventory.setVisibility(View.GONE);
            employees.setVisibility(View.GONE);
            audit.setVisibility(View.GONE);
            settings.setVisibility(View.GONE);
        }
    }

    private void initViews() {
        sales = findViewById(R.id.btnSales);
        orders = findViewById(R.id.btnOrders);
        inventory = findViewById(R.id.btnInventory);
        employees = findViewById(R.id.btnEmployee);
        audit = findViewById(R.id.btnAudit);
        settings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);
        btnTime = findViewById(R.id.btnTime);
    }
}
