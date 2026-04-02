package com.example.task31c;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuizActivity extends AppCompatActivity {

    TextView textQuestion;
    RadioGroup radioGroup;
    RadioButton option1, option2,option3, option4;
    Button buttonSubmit, buttonNext;

    ProgressBar progressBar;

    int currentQuestion = 0;

    String[] questions = {
            "Where is Melbourne Located?",
            "When did the first man walk on the moon",
            "What is 2 + 2",
            "What is the traditional name for soccer",
            "What Uni are you attending"
    };

    String[][] options = {
            {"NSW", "WA", "VIC", "ACT"},
            {"2026", "1969", "1936", "2005"},
            {"2", "5", "4", "8"},
            {"Soccer", "BallBall", "Football", "FootFoot"},
            {"Deakin", "RMIT", "Harvard", "Swinburne"}
    };

    int[] answers = {2, 1, 2, 2, 0};
    int score = 0;
    boolean answered = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);

        textQuestion = findViewById(R.id.textQuestion);
        radioGroup = findViewById(R.id.radioGroup);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonNext = findViewById(R.id.buttonNext);
        progressBar = findViewById(R.id.progressBar);

        buttonSubmit.setOnClickListener(v ->{
            if (answered) return;
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) return;
            answered = true;

            int selectedIndex = radioGroup.indexOfChild(findViewById(selectedId));

            for (int i = 0; i < radioGroup.getChildCount(); i++) {
                RadioButton rb = (RadioButton) radioGroup.getChildAt(i);

                if (i == answers[currentQuestion]) {
                    rb.setBackgroundColor(Color.GREEN);
                } else if (i == selectedIndex) {
                    rb.setBackgroundColor(Color.RED);
                }

                rb.setEnabled(false); // lock answers
            }
            if (selectedIndex == answers[currentQuestion]) {
                score++;
            }
        });
        buttonNext.setOnClickListener(v ->{
            currentQuestion++;
            answered = false;

            if (currentQuestion < questions.length) {
                loadQuestion();
            } else {
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class );
                intent.putExtra("score", score);
                intent.putExtra("username", getIntent().getStringExtra("username"));
                startActivity(intent);
                finish();
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        loadQuestion();
    }
    private void loadQuestion(){
        textQuestion.setText(questions[currentQuestion]);

        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
        option4.setText(options[currentQuestion][3]);

        radioGroup.clearCheck();
        progressBar.setMax(questions.length);
        progressBar.setProgress(currentQuestion + 1);

        for (int i =0; i < radioGroup.getChildCount(); i++) {
            RadioButton rb = (RadioButton) radioGroup.getChildAt(i);
            rb.setBackgroundColor(Color.TRANSPARENT);
            rb.setEnabled(true);
        }
    }


}