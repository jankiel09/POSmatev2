package com.example.posmatev2;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.posmatev2.datamodels.CartItem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SalesActivity extends AppCompatActivity {

    Button btnBack, btnTakeOrder, btnSelectPayment, btnAddDiscounts, btnAddMembership;
    RadioButton rbDineIn, rbTakeout, rbDriveThru;
    RadioGroup rgDineOption;
    LinearLayout layoutDineOption, layoutOrderSummary;
    TextView tvSubtotal, tvTax;
    RecyclerView recyclerViewCategories, recyclerViewOrder;
    
    private List<CartItem> cartList = new ArrayList<>();
    private double subtotal = 0;
    private double discount = 0;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sales);

        dbHelper = new DatabaseHelper(this);

        // Root view ID 'main' must exist in XML
        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
        
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnTakeOrder = findViewById(R.id.btnTakeOrder);
        btnSelectPayment = findViewById(R.id.btnSelectPayment);
        btnAddDiscounts = findViewById(R.id.btnAddDiscounts);
        btnAddMembership = findViewById(R.id.btnAddMembership);
        
        rbDineIn = findViewById(R.id.rbDineIn);
        rbTakeout = findViewById(R.id.rbTakeout);
        rbDriveThru = findViewById(R.id.rbDriveThru);
        rgDineOption = findViewById(R.id.rgDineOption);
        
        layoutDineOption = findViewById(R.id.layoutDineOption);
        layoutOrderSummary = findViewById(R.id.layoutOrderSummary);
        
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvTax = findViewById(R.id.tvTax);
        
        recyclerViewCategories = findViewById(R.id.recyclerViewCategories);
        recyclerViewOrder = findViewById(R.id.recyclerViewOrder);
    }

    private void setupClickListeners() {
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnTakeOrder != null) {
            btnTakeOrder.setOnClickListener(v -> {
                layoutDineOption.setVisibility(View.GONE);
                layoutOrderSummary.setVisibility(View.VISIBLE);
            });
        }
        
        if (btnSelectPayment != null) {
            btnSelectPayment.setOnClickListener(v -> createOrder());
        }
    }

    private void updateTotals() {
        subtotal = 0;
        for (CartItem item : cartList) {
            subtotal += item.getPrice() * item.getQuantity();
        }

        double discountedSubtotal = subtotal - discount;
        if (discountedSubtotal < 0) discountedSubtotal = 0;

        // Philippines Standard: 12% VAT
        double tax = discountedSubtotal * 0.12;
        double finalTotal = discountedSubtotal + tax;

        tvSubtotal.setText(String.format(Locale.US, "₱%.2f", discountedSubtotal));
        tvTax.setText(String.format(Locale.US, "₱%.2f", tax));
    }

    private void createOrder() {
        if (cartList.isEmpty()) {
            Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        StringBuilder details = new StringBuilder();

        double total = (subtotal - discount) * 1.12;

        for (CartItem item : cartList) {
            details.append(item.getName()).append(" x").append(item.getQuantity()).append("\n");

            // Deduct from inventory
            db.execSQL("UPDATE " + DatabaseHelper.TABLE_INVENTORY +
                            " SET " + DatabaseHelper.COL_INVENTORY_QUANTITY + " = " + DatabaseHelper.COL_INVENTORY_QUANTITY + " - " + item.getQuantity() +
                            " WHERE " + DatabaseHelper.COL_INVENTORY_NAME + " = ?",
                    new String[]{item.getName()});
        }

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_ORDER_DETAILS, details.toString());
        values.put(DatabaseHelper.COL_ORDER_TOTAL, total);
        values.put(DatabaseHelper.COL_ORDER_STATUS, "Completed");
        values.put(DatabaseHelper.COL_ORDER_DATE, new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date()));

        db.insert(DatabaseHelper.TABLE_ORDERS, null, values);

        showReceipt(details.toString(), total);

        // Reset
        cartList.clear();
        discount = 0;
        updateTotals();
        
        layoutOrderSummary.setVisibility(View.GONE);
        layoutDineOption.setVisibility(View.VISIBLE);
    }

    private void showReceipt(String details, double total) {
        Toast.makeText(this, "Sale completed. Total: ₱" + String.format(Locale.US, "%.2f", total), Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
