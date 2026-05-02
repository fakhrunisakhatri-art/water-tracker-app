package com.fakhrunisa.watertrackerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView waterCount;
    Button small, regular, large, bottle;

    int total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        waterCount = findViewById(R.id.waterCount);
        small = findViewById(R.id.smallGlass);
        regular = findViewById(R.id.regularGlass);
        large = findViewById(R.id.largeGlass);
        bottle = findViewById(R.id.bottle);

        small.setOnClickListener(v -> addWater(1));
        regular.setOnClickListener(v -> addWater(2));
        large.setOnClickListener(v -> addWater(3));
        bottle.setOnClickListener(v -> addWater(5));
    }

    private void addWater(int amount){
        total += amount;
        waterCount.setText(String.valueOf(total));
    }
}