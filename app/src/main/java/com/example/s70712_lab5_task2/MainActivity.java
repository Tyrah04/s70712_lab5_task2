package com.example.s70712_lab5_task2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial, btnPolice; // Added btnPolice declaration

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind Views
        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);

        // Fixed the syntax error here
        btnPolice = findViewById(R.id.btnPolice);

        // Listener for the Custom Dial (User Input)
        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = etPhone.getText().toString().trim();

                // Logic for empty input or formatting Malaysian numbers
                if (phoneNumber.isEmpty()) {
                    phoneNumber = "999";
                } else if (phoneNumber.startsWith("0")) {
                    phoneNumber = "+60" + phoneNumber.substring(1);
                }

                Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                dialIntent.setData(Uri.parse("tel:" + phoneNumber));
                startActivity(dialIntent);
            }
        });

        // Listener for the dedicated Police button
        btnPolice.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:999"));
            startActivity(intent);
        });
    }
}