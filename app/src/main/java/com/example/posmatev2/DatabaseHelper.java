package com.example.posmatev2;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "POSMATEv2.db";
    public static final int DATABASE_VERSION = 3;

    // table
    public static final String TABLE_INVENTORY = "inventory";
    public static final String TABLE_ORDERS = "orders";
    public static final String TABLE_EMPLOYEES = "employees";
    public static final String TABLE_CART = "cart";
    public static final String TABLE_CATEGORIES = "categories";
    public static final String TABLE_FOOD = "food";

    // column inventory

    public static final String COL_INVENTORY_ID = "id";
    public static final String COL_INVENTORY_NAME = "name";
    public static final String COL_INVENTORY_PRICE = "price";
    public static final String COL_INVENTORY_QUANTITY = "quantity";
    public static final String COL_INVENTORY_CATEGORY = "category";

    // column orders

    public static final String COL_ORDER_ID = "id";
    public static final String COL_ORDER_DETAILS = "details";
    public static final String COL_ORDER_STATUS = "status";
    public static final String COL_ORDER_DATE = "date";

    public static final String COL_ORDER_TOTAL = "total";

    // column employees

    public static final String COL_EMP_USER = "user";
    public static final String COL_EMP_PASS = "pass";
    public static final String COL_EMP_ROLE = "role";

    // column cart

    public static final String COL_CART_PRICE_ = "price";
    public static final String COL_CART_QUANTITY = "quantity";

    // column categories

    public static final String COL_CATEGORY_NAME = "name";

    // column food

    public static final String COL_FOOD_ID_ = "id";
    public static final String COL_FOOD_NAME = "name";
    public static final String COL_FOOD_PRICE = "price";
    public static final String COL_FOOD_CATEGORY = "category";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //sql to create inventory
        String createInventory =
                "CREATE TABLE " +
                        TABLE_INVENTORY + " (" +
                        COL_INVENTORY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_INVENTORY_NAME + " TEXT, " +
                        COL_INVENTORY_PRICE + " REAL, " +
                        COL_INVENTORY_QUANTITY + " INTEGER, " +
                        COL_INVENTORY_CATEGORY + " TEXT)";
        db.execSQL(createInventory);

        //sql to create orders
        String createOrders =
                "CREATE TABLE " +
                        TABLE_ORDERS + " (" +
                        COL_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_ORDER_DETAILS + " TEXT, " +
                        COL_ORDER_STATUS + " TEXT, " +
                        COL_ORDER_DATE + " TEXT" +
                        COL_ORDER_TOTAL + "REAL)";
        db.execSQL(createOrders);

        String createEmployees =
                "CREATE TABLE " + TABLE_EMPLOYEES + " (" +
                        COL_EMP_USER + " TEXT PRIMARY KEY, " +
                        COL_EMP_PASS + " TEXT, " +
                        COL_EMP_ROLE + " TEXT)";
        db.execSQL(createEmployees);

        String createCart =
                "CREATE TABLE " + TABLE_CART + " (" +
                        COL_CART_PRICE_ + " REAL, " +
                        COL_CART_QUANTITY + " INTEGER)";
        db.execSQL(createCart);

        String createCategories =
                "CREATE TABLE " + TABLE_CATEGORIES + " (" +
                        COL_CATEGORY_NAME + " TEXT PRIMARY KEY)";
        db.execSQL(createCategories);

        String createFood =
                "CREATE TABLE " + TABLE_FOOD + " (" +
                        COL_FOOD_ID_ + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_FOOD_NAME + " TEXT, " +
                        COL_FOOD_PRICE + " REAL, " +
                        COL_FOOD_CATEGORY + " TEXT)";
        db.execSQL(createFood);
        seedData(db);
    }

    private void seedData(SQLiteDatabase db) {
        // admin acc (full access)
        ContentValues admin = new ContentValues();
        admin.put(COL_EMP_USER, "admin123");
        admin.put(COL_EMP_PASS, "admin");
        admin.put(COL_EMP_ROLE, "admin");
        db.insert(TABLE_EMPLOYEES, null, admin);

        // Inventory acc
        ContentValues inventory = new ContentValues();
        inventory.put(COL_EMP_USER, "inventory123");
        inventory.put(COL_EMP_PASS, "inventory");
        inventory.put(COL_EMP_ROLE, "inventory");
        db.insert(TABLE_EMPLOYEES, null, inventory);

        // Sales acc
        ContentValues sales = new ContentValues();
        sales.put(COL_EMP_USER, "sales123");
        sales.put(COL_EMP_PASS, "sales");
        sales.put(COL_EMP_ROLE, "sales");
        db.insert(TABLE_EMPLOYEES, null, sales);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EMPLOYEES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOOD);
        onCreate(db);
    }
}
