package com.example.themefontpreflab;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView txtPreview;
    Spinner spinnerTheme;
    SeekBar seekFont;
    Button btnSave;
    PrefManager prefManager;

    String[] themes = {"Blue", "Dark", "Light"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtPreview = findViewById(R.id.txtPreview);
        spinnerTheme = findViewById(R.id.spinnerTheme);
        seekFont = findViewById(R.id.seekFont);
        btnSave = findViewById(R.id.btnSave);

        prefManager = new PrefManager(this);

        // Spinner Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                themes
        );
        spinnerTheme.setAdapter(adapter);

        // Load saved values
        loadSettings();

        // SeekBar Listener
        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress < 12) progress = 12;
                txtPreview.setTextSize(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Save Button
        btnSave.setOnClickListener(v -> {
            String theme = spinnerTheme.getSelectedItem().toString();
            int fontSize = seekFont.getProgress();

            prefManager.saveSettings(theme, fontSize);
            applyTheme(theme);

            Toast.makeText(MainActivity.this,
                    "Settings Saved",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void loadSettings() {
        String theme = prefManager.getTheme();
        int fontSize = prefManager.getFontSize();

        txtPreview.setTextSize(fontSize);
        seekFont.setProgress(fontSize);

        for (int i = 0; i < themes.length; i++) {
            if (themes[i].equals(theme)) {
                spinnerTheme.setSelection(i);
                break;
            }
        }

        applyTheme(theme);
    }

    private void applyTheme(String theme) {
        View root = findViewById(android.R.id.content);

        switch (theme) {
            case "Dark":
                root.setBackgroundColor(Color.DKGRAY);
                txtPreview.setTextColor(Color.WHITE);
                break;

            case "Light":
                root.setBackgroundColor(Color.WHITE);
                txtPreview.setTextColor(Color.BLACK);
                break;

            default:
                root.setBackgroundColor(Color.parseColor("#BBDEFB"));
                txtPreview.setTextColor(Color.BLACK);
                break;
        }
    }
}
