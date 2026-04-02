package com.example.task31c;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    TextView textResult;
    Button buttonNewQuiz, buttonFinish;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        textResult = findViewById(R.id.textResult);
        buttonNewQuiz = findViewById(R.id.buttonNewQuiz);
        buttonFinish = findViewById(R.id.buttonFinish);

        int score = getIntent().getIntExtra("score", 0);
        String name = getIntent().getStringExtra("username");

        buttonNewQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.putExtra("username", name);
            startActivity(intent);
            finish();
        });

        buttonFinish.setOnClickListener(v -> {
            finishAffinity();
        });

        textResult.setText(name + " ,Your final score is " + score);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}