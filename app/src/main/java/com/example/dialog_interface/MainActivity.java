package com.example.dialog_interface;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.example.dialog_interface.databinding.ActivityMainBinding;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "dialog_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean darkMode = prefs.getBoolean(KEY_DARK_MODE, false);
        AppCompatDelegate.setDefaultNightMode(
                darkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );

        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupThemeSwitch(darkMode);
        setupDateTimePickers();
        setupDialogs();
    }

    private void setupThemeSwitch(boolean darkModeInitially) {
        SwitchMaterial switchTheme = binding.switchTheme;
        switchTheme.setChecked(darkModeInitially);

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean(KEY_DARK_MODE, isChecked).apply();

            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }


    private void setupDateTimePickers() {
        binding.btnPickDate.setOnClickListener(v -> showDatePicker());
        binding.btnPickTime.setOnClickListener(v -> showTimePicker());
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year  = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day   = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (DatePicker view, int y, int m, int d) -> {
                    String dateText = d + "/" + (m + 1) + "/" + y;
                    binding.tvSelectedDate.setText(dateText);
                },
                year, month, day
        );
        dialog.show();
    }

    private void showTimePicker() {
        final Calendar calendar = Calendar.getInstance();
        int hour   = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog dialog = new TimePickerDialog(
                this,
                (view, h, m) -> {
                    String timeText = String.format("%02d:%02d", h, m);
                    binding.tvSelectedTime.setText(timeText);
                },
                hour, minute, true
        );
        dialog.show();
    }


    private void setupDialogs() {
        binding.btnShowAlert.setOnClickListener(v -> showSimpleAlert());
        binding.btnSaveReminder.setOnClickListener(v -> showReminderDialog());
        binding.btnShowNumbers.setOnClickListener(v -> showNumbersDialog());
    }

    private void showSimpleAlert() {
        new AlertDialog.Builder(this)
                .setTitle("AlertDialog نمونه")
                .setMessage("این یک AlertDialog ساده برای تمرین است.")
                .setPositiveButton("باشه", null)
                .show();
    }

    private void showReminderDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_reminder, null);
        TextInputEditText etTitle = dialogView.findViewById(R.id.etReminderTitle);

        new AlertDialog.Builder(this)
                .setTitle("ایجاد یادآور")
                .setView(dialogView)
                .setPositiveButton("ذخیره", (DialogInterface dialog, int which) -> {
                    String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
                    if (title.isEmpty()) {
                        Toast.makeText(this, "عنوان خالی است!", Toast.LENGTH_SHORT).show();
                    } else {
                        binding.tvReminder.setText("یادآور: " + title);
                        Toast.makeText(this, "یادآور ذخیره شد", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("انصراف", null)
                .show();
    }

    private void showNumbersDialog() {
        final String[] numbers = {"۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹", "۱۰"};

        new AlertDialog.Builder(this)
                .setTitle("یک عدد انتخاب کن")
                .setItems(numbers, (dialog, which) -> {
                    String selected = numbers[which];
                    Toast.makeText(this, "عدد انتخابی: " + selected, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("بستن", null)
                .show();
    }
}