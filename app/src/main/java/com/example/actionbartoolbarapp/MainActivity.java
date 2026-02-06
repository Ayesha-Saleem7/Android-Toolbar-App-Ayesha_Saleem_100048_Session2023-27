package com.example.actionbartoolbarapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Force Light Mode
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Fail-safe: Set background color programmatically
        getWindow().getDecorView().setBackgroundColor(Color.WHITE);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("App Bar Demo");
        }

        // Button Click Listeners
        findViewById(R.id.btn_action_bar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DefaultActionBarActivity.class));
            }
        });

        findViewById(R.id.btn_toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ToolbarActivity.class));
            }
        });

        findViewById(R.id.btn_custom_toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CustomToolbarActivity.class));
            }
        });
    }
}
