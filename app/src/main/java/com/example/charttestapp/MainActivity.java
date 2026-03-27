package com.example.charttestapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnBarChart = findViewById(R.id.btnBarChart);
        Button btnPieChart = findViewById(R.id.btnPieChart);
        Button btnGanttChart = findViewById(R.id.btnGanttChart);

        btnBarChart.setOnClickListener(v ->
                startActivity(new Intent(this, BarChartActivity.class)));

        btnPieChart.setOnClickListener(v ->
                startActivity(new Intent(this, PieChartActivity.class)));

        btnGanttChart.setOnClickListener(v ->
                startActivity(new Intent(this, GanttChartActivity.class)));
    }
}