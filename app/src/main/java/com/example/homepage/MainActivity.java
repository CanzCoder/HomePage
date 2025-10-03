package com.example.homepage;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout btnNewNote;
    ImageView navHome, navUser;
    View navAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnNewNote = findViewById(R.id.btn_new_note);
        navHome = findViewById(R.id.nav_home);
        navUser = findViewById(R.id.nav_user);
        navAdd = findViewById(R.id.bottom_nav).findViewById(R.id.nav_add);
        btnNewNote.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "New Note Clicked", Toast.LENGTH_SHORT).show()
        );
        navHome.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Home Clicked", Toast.LENGTH_SHORT).show()
        );
        navUser.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "User Clicked", Toast.LENGTH_SHORT).show()
        );
        navAdd.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Add Clicked", Toast.LENGTH_SHORT).show()
        );
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}