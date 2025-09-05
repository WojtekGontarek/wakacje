package com.example.odliczanie;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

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
        LocalDate holidaysStart = lastSaturdayOfJune(LocalDate.now().getYear());
        if (LocalDate.now().getYear()-holidaysStart.getYear()>1) {
            holidaysStart = lastSaturdayOfJune(LocalDate.now().getYear()+1);
        }

        TextView holidaysDate = findViewById(R.id.holidays_start);
        holidaysDate.setText(String.format("Wakacje zaczynaja sie: %s", holidaysStart.toString()));

        long days = ChronoUnit.DAYS.between(LocalDate.now(), holidaysStart);
        EditText editText = findViewById(R.id.days_to_holidays);
        editText.setText(String.valueOf(days));

        if (LocalDate.now().isBefore(firstSchoolDay(LocalDate.now().getYear())) && LocalDate.now().isAfter(holidaysStart.minusDays(1))){
            editText.setText("Wakacje trwaja");
        }

    }
    private LocalDate lastSaturdayOfJune(int year) {
        LocalDate last = LocalDate.of(year, 6, 30);
        while (last.getDayOfWeek() != DayOfWeek.SATURDAY) {
            last = last.minusDays(1);
        }

        return last;
    }

    private LocalDate firstSchoolDay (int year) {
        LocalDate end = LocalDate.of(year, 9, 1);
        if (end.getDayOfWeek() == DayOfWeek.SATURDAY) end = LocalDate.of(year, 9, 3);
        else if (end.getDayOfWeek() == DayOfWeek.SUNDAY) end = LocalDate.of(year, 9, 2);
        return end;
    }
}