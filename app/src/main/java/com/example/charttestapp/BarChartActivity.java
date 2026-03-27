package com.example.charttestapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class BarChartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bar_chart);

        BarChart chart = findViewById(R.id.barChart);

        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0f, 945f));
        entries.add(new BarEntry(1f, 1040f));
        entries.add(new BarEntry(2f, 1133f));
        entries.add(new BarEntry(3f, 1240f));
        entries.add(new BarEntry(4f, 1369f));
        entries.add(new BarEntry(5f, 1487f));
        entries.add(new BarEntry(6f, 1501f));
        entries.add(new BarEntry(7f, 1645f));
        entries.add(new BarEntry(8f, 1578f));
        entries.add(new BarEntry(9f, 1695f));

        BarDataSet dataSet = new BarDataSet(entries, "No Of Employee");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);

        BarData data = new BarData(dataSet);
        chart.setData(data);
        chart.animateY(5000);
        chart.invalidate();
    }
}