package com.example.timeryzadanie;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView textView;
    Button b1, b2, b3, b4, b5;
    Button[] przyciski;

    int aktualnaLiczba = 0;
    Handler handler = new Handler();
    Random random = new Random();

    Runnable zmienLiczbe = new Runnable() {
        @Override
        public void run() {
            aktualnaLiczba = random.nextInt(10) + 1;
            textView.setText(String.valueOf(aktualnaLiczba));

            handler.postDelayed(this, 2000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.textView);
        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        b3 = findViewById(R.id.button3);
        b4 = findViewById(R.id.button4);
        b5 = findViewById(R.id.button5);

        przyciski = new Button[]{b1, b2, b3, b4, b5};

        ustawLiczbyNaPrzyciskach();
        ustawKliki();

        handler.post(zmienLiczbe);
    }

    void ustawLiczbyNaPrzyciskach() {
        int[] liczby = new int[5];
        int i = 0;

        while (i < 5) {
            int los = random.nextInt(10) + 1;

            boolean istnieje = false;
            for (int j = 0; j < i; j++) {
                if (liczby[j] == los) {
                    istnieje = true;
                    break;
                }
            }

            if (!istnieje) {
                liczby[i] = los;
                i++;
            }
        }

        for (int k = 0; k < przyciski.length; k++) {
            przyciski[k].setText(String.valueOf(liczby[k]));
        }
    }

    void ustawKliki() {
        for (Button b : przyciski) {
            b.setOnClickListener(v -> {
                int liczbaZPrzycisku = Integer.parseInt(b.getText().toString());

                if (liczbaZPrzycisku == aktualnaLiczba) {
                    b.setBackgroundColor(Color.GREEN);
                }
            });
        }
    }
}