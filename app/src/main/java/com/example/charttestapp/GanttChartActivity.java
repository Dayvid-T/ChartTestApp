package com.example.charttestapp;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.GanttChart;
import com.github.mikephil.charting.data.GanttChartData;
import com.github.mikephil.charting.data.GanttTask;

public class GanttChartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gantt_chart);

        GanttChart chart = findViewById(R.id.ganttChart);

        GanttChartData ganttData = new GanttChartData();

        // Project timeline over 365 days with heavy overlaps
        ganttData.addTask(new GanttTask("Requirements",   0,  60, Color.rgb(255, 107, 107)));  // Red:        0-60
        ganttData.addTask(new GanttTask("UI Design",     20,  80, Color.rgb(255, 159,  64)));  // Orange:    20-100
        ganttData.addTask(new GanttTask("Architecture",  15,  75, Color.rgb(255, 205,  86)));  // Yellow:    15-90
        ganttData.addTask(new GanttTask("Backend Dev",   50, 120, Color.rgb( 75, 192, 192)));  // Teal:     50-170
        ganttData.addTask(new GanttTask("Frontend Dev",  60, 110, Color.rgb( 54, 162, 235)));  // Blue:     60-170
        ganttData.addTask(new GanttTask("Database",      40,  90, Color.rgb(153, 102, 255)));  // Purple:   40-130
        ganttData.addTask(new GanttTask("Integration",  140,  60, Color.rgb( 76, 175,  80)));  // Green:   140-200
        ganttData.addTask(new GanttTask("Testing",      160,  80, Color.rgb(255, 193,   7)));  // Amber:   160-240
        ganttData.addTask(new GanttTask("Bug Fixes",    200,  70, Color.rgb(233,  30,  99)));  // Pink:    200-270
        ganttData.addTask(new GanttTask("Deployment",   250, 115, Color.rgb( 33, 150, 243)));  // Blue:    250-365

        chart.setData(ganttData);
    }
}