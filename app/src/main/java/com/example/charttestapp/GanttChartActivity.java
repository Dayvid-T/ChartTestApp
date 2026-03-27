package com.example.charttestapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class GanttChartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gantt_chart);

        HorizontalBarChart chart = findViewById(R.id.ganttChart);

        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0f, new float[]{0f, 3f}));
        entries.add(new BarEntry(1f, new float[]{2f, 4f}));
        entries.add(new BarEntry(2f, new float[]{5f, 2f}));
        entries.add(new BarEntry(3f, new float[]{1f, 5f}));

        BarDataSet dataSet = new BarDataSet(entries, "Tasks");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setDrawValues(false);

        BarData data = new BarData(dataSet);
        chart.setData(data);
        chart.setFitBars(true);
        chart.animateX(1500);
        chart.invalidate();
    }
}