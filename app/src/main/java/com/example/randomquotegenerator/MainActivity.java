package com.example.randomquotegenerator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView quoteText;
    Button btnNewQuote;

    String[] quotes = {
            "Believe in yourself.",
            "Dream big and work hard.",
            "Success is not final.",
            "Never give up.",
            "Stay positive and strong.",
            "Every day is a new opportunity."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteText = findViewById(R.id.quoteText);
        btnNewQuote = findViewById(R.id.btnNewQuote);

        btnNewQuote.setOnClickListener(v -> {
            Random random = new Random();
            int index = random.nextInt(quotes.length);
            quoteText.setText(quotes[index]);
        });
    }
}