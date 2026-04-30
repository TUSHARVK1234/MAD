package com.example.progressbar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar1, progressBar2;
    TextView txtPercent1, txtPercent2;

    Button btnDownload1, btnPause1, btnDownload2, btnPause2;

    int progress1 = 0;
    int progress2 = 0;

    boolean running1 = false;
    boolean running2 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar1 = findViewById(R.id.progressBar1);
        progressBar2 = findViewById(R.id.progressBar2);

        txtPercent1 = findViewById(R.id.txtPercent1);
        txtPercent2 = findViewById(R.id.txtPercent2);

        btnDownload1 = findViewById(R.id.btnDownload1);
        btnPause1 = findViewById(R.id.btnPause1);

        btnDownload2 = findViewById(R.id.btnDownload2);
        btnPause2 = findViewById(R.id.btnPause2);

        btnDownload1.setOnClickListener(v -> startDownload1());
        btnPause1.setOnClickListener(v -> running1 = false);

        btnDownload2.setOnClickListener(v -> startDownload2());
        btnPause2.setOnClickListener(v -> running2 = false);
    }

    private void startDownload1() {

        running1 = true;

        new Thread(() -> {

            while (progress1 <= 100 && running1) {

                int value = progress1;

                runOnUiThread(() -> {
                    progressBar1.setProgress(value);
                    txtPercent1.setText(value + "%");
                });

                progress1++;

                try {
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }).start();
    }

    private void startDownload2() {

        running2 = true;

        new Thread(() -> {

            while (progress2 <= 100 && running2) {

                int value = progress2;

                runOnUiThread(() -> {
                    progressBar2.setProgress(value);
                    txtPercent2.setText(value + "%");
                });

                progress2++;

                try {
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }).start();
    }
}