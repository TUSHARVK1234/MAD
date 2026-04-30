package com.example.intent1;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    Button btnSms, btnCall, btnSettings, btnNetwork;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSms = findViewById(R.id.btnSms);
        btnCall = findViewById(R.id.btnCall);
        btnSettings = findViewById(R.id.btnSettings);
        btnNetwork = findViewById(R.id.btnNetwork);

        // SEND SMS (Implicit Intent)
        btnSms.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:9876543210"));
            intent.putExtra("sms_body", "Hello from Intent1 App");
            startActivity(intent);
        });

        // MAKE CALL (Implicit Intent)
        btnCall.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.CALL_PHONE)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CALL_PHONE}, 1);
            } else {
                Intent intent = new Intent(Intent.ACTION_CALL);
                intent.setData(Uri.parse("tel:9876543210"));
                startActivity(intent);
            }
        });

        // OPEN SETTINGS (Implicit Intent)
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_SETTINGS);
            startActivity(intent);
        });

        // FETCH NETWORK DETAILS
        btnNetwork.setOnClickListener(v -> {

            TelephonyManager tm =
                    (TelephonyManager) getSystemService(TELEPHONY_SERVICE);

            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.READ_PHONE_STATE)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_PHONE_STATE}, 2);
                return;
            }

            String operator = tm.getNetworkOperatorName();
            String type;

            switch (tm.getNetworkType()) {
                case TelephonyManager.NETWORK_TYPE_LTE:
                    type = "4G LTE";
                    break;
                case TelephonyManager.NETWORK_TYPE_NR:
                    type = "5G";
                    break;
                default:
                    type = "Other Network";
            }

            Toast.makeText(this,
                    "Operator: " + operator +
                            "\nType: " + type,
                    Toast.LENGTH_LONG).show();
        });
    }
}
