package com.example.posmatev2;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.posmatev2.adapters.InventoryAdapter;
import com.example.posmatev2.datamodels.InventoryItem;

import java.util.ArrayList;
import java.util.List;

public class InventoryActivity extends AppCompatActivity {

    Toolbar toolbar;
    EditText etItemName, etPrice, etQuantity;
    Spinner sCategory;
    Button btnAdd;
    RecyclerView rvInventory;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inventory);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        initViews();
        setupCategorySpinner();
        loadInventory();

        btnAdd.setOnClickListener(v -> {
            saveItem();
        });
    }

    private void setupCategorySpinner() {
        List<String> categoryNames = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery("SELECT " + DatabaseHelper.COL_CATEGORY_NAME + " FROM " + DatabaseHelper.TABLE_CATEGORIES, null);
        if (cursor.moveToFirst()) {
            do {
                categoryNames.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();

        if (categoryNames.isEmpty()) {
            categoryNames.add("Food");
            categoryNames.add("Drinks");
            categoryNames.add("Other");
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categoryNames);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sCategory.setAdapter(spinnerAdapter);
    }

    private void saveItem() {
        String name = etItemName.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String qtyStr = etQuantity.getText().toString().trim();

        if (name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int qty = Integer.parseInt(qtyStr);
            String category = sCategory.getSelectedItem() != null ? sCategory.getSelectedItem().toString() : "Uncategorized";

            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COL_INVENTORY_NAME, name);
            values.put(DatabaseHelper.COL_INVENTORY_PRICE, price);
            values.put(DatabaseHelper.COL_INVENTORY_QUANTITY, qty);
            values.put(DatabaseHelper.COL_INVENTORY_CATEGORY, category);

            long id = dbHelper.getWritableDatabase().insert(DatabaseHelper.TABLE_INVENTORY, null, values);

            if (id != -1) {
                Toast.makeText(this, "Item added to inventory", Toast.LENGTH_SHORT).show();
                clearInputs();
                loadInventory();
            } else {
                Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearInputs() {
        etItemName.setText("");
        etPrice.setText("");
        etQuantity.setText("");
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        etItemName = findViewById(R.id.etItemName);
        etPrice = findViewById(R.id.etPrice);
        etQuantity = findViewById(R.id.etQuantity);
        sCategory = findViewById(R.id.sCategory);
        btnAdd = findViewById(R.id.btnAdd);
        rvInventory = findViewById(R.id.Inventory);

        if (rvInventory != null) {
            rvInventory.setLayoutManager(new LinearLayoutManager(this));
        }

        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Inventory");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Returns to MenuActivity which is in the backstack
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadInventory() {
        if (rvInventory == null) return;
        List<InventoryItem> list = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_INVENTORY, null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new InventoryItem(cursor.getInt(0), cursor.getString(1), cursor.getDouble(2), cursor.getInt(3), cursor.getString(4)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        InventoryAdapter adapter = new InventoryAdapter(list);
        rvInventory.setAdapter(adapter);
    }
}
