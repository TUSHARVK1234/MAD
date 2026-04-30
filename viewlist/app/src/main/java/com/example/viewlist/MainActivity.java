package com.example.viewlist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    // Options to display in ListView
    String[] menuOptions = {
            "Home",
            "Profile",
            "Settings",
            "Notifications",
            "Help",
            "About",
            "Logout"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect this Java file with XML
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        // Adapter connects data to ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                menuOptions
        );

        listView.setAdapter(adapter);

        // Click listener
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String clickedItem = menuOptions[position];

            Toast.makeText(
                    MainActivity.this,
                    "You selected: " + clickedItem,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
