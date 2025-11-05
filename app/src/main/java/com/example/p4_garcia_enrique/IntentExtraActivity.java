package com.example.p4_garcia_enrique;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class IntentExtraActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent_extra);

        EditText etEmail = findViewById(R.id.etEmail);
        Button btnEnviar = findViewById(R.id.btnEnviarEmail);

        btnEnviar.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            if (!email.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:" + email));
                intent.putExtra(Intent.EXTRA_SUBJECT, "Missatge de prova");
                intent.putExtra(Intent.EXTRA_TEXT, "Hola! Aquest és un correu enviat des de la pràctica Pt4.");

                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "No hi ha cap aplicació de correu instal·lada", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Introdueix un correu electrònic", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
