package com.example.charttestapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class PieChartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pie_chart);

        PieChart pieChart = findViewById(R.id.pieChart);

        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(945f, "2008"));
        entries.add(new PieEntry(1040f, "2009"));
        entries.add(new PieEntry(1133f, "2010"));
        entries.add(new PieEntry(1240f, "2011"));
        entries.add(new PieEntry(1369f, "2012"));
        entries.add(new PieEntry(1487f, "2013"));
        entries.add(new PieEntry(1501f, "2014"));
        entries.add(new PieEntry(1645f, "2015"));
        entries.add(new PieEntry(1578f, "2016"));
        entries.add(new PieEntry(1695f, "2017"));

        PieDataSet dataSet = new PieDataSet(entries, "Number Of Employees");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.animateXY(5000, 5000);
        pieChart.invalidate();
    }
}