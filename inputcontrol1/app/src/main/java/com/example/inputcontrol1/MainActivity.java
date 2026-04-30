package com.example.inputcontrol1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    RadioGroup radioGroup;
    CheckBox checkJava, checkAndroid;
    ToggleButton toggleButton;
    Button btnSubmit;

    String[] courses = {"Java", "Android", "Python", "C++"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        radioGroup = findViewById(R.id.radioGroup);
        checkJava = findViewById(R.id.checkJava);
        checkAndroid = findViewById(R.id.checkAndroid);
        toggleButton = findViewById(R.id.toggleButton);
        btnSubmit = findViewById(R.id.btnSubmit);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        courses);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {

            String result = "Course: " + spinner.getSelectedItem() + "\n";

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                result += "Gender: " + rb.getText() + "\n";
            }

            if (checkJava.isChecked())
                result += "Java Selected\n";

            if (checkAndroid.isChecked())
                result += "Android Selected\n";

            result += toggleButton.isChecked() ? "Toggle ON" : "Toggle OFF";

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Your Selection")
                    .setMessage(result)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}