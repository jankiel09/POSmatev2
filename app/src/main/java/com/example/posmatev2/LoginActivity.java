package com.example.posmatev2;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText user, pass;
    Button login;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        initViews();
        dbHelper = new DatabaseHelper(this);

        login.setOnClickListener(v -> {
            String username = user.getText().toString();
            String password = pass.getText().toString();

            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.query(DatabaseHelper.TABLE_EMPLOYEES,
                    new String[]{DatabaseHelper.COL_EMP_ROLE},

                    DatabaseHelper.COL_EMP_USER + "=? AND " + DatabaseHelper.COL_EMP_PASS + "=?",
                    new String[]{username, password}, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                String role = cursor.getString(0);
                cursor.close();

                // dbHelper.addAuditLog("User " + username + " logged in as " + role);

                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                intent.putExtra("ROLE", role);
                intent.putExtra("USERNAME", username);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Invalid ID or Password", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void initViews() {

        user = findViewById(R.id.input_user);
        pass = findViewById(R.id.input_pass);
        login = findViewById(R.id.btnLogin);

    }
}