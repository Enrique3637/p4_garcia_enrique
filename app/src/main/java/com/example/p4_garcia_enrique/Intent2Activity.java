package com.example.p4_garcia_enrique;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Intent2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent2);

        EditText etUrl = findViewById(R.id.etUrl);
        Button btnObrir = findViewById(R.id.btnObrirUrl);

        btnObrir.setOnClickListener(v -> {
            String url = etUrl.getText().toString().trim();

            if (!url.isEmpty()) {
                System.out.println(url);
                if (!url.startsWith("http")) {
                    url = "http://" + url;
                }

                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                //if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                //} else {
                 //   Toast.makeText(this, "Cap aplicació pot obrir aquesta URL", Toast.LENGTH_SHORT).show();
                //}
            } else {
                Toast.makeText(this, "Introdueix una URL vàlida", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
