package com.example.p4_garcia_enrique;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.provider.AlarmClock;

public class MainActivity extends AppCompatActivity {

    private Button btnAlarma;
    private Button btnIntent2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAlarma = findViewById(R.id.btnCrearAlarma);
        btnIntent2 = findViewById(R.id.btnIntent2);

        btnAlarma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                crearAlarma();
            }
        });

        btnIntent2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Intent2Activity.class);
                startActivity(intent);
            }
        });
    }

    private void crearAlarma() {
        Intent intent = new Intent(AlarmClock.ACTION_SET_ALARM)
                .putExtra(AlarmClock.EXTRA_MESSAGE, "Despertar per classe!")
                .putExtra(AlarmClock.EXTRA_HOUR, 8)
                .putExtra(AlarmClock.EXTRA_MINUTES, 0);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aquest dispositiu no permet crear alarmes.", Toast.LENGTH_SHORT).show();
        }
    }
}