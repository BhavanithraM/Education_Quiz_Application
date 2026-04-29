package com.example.eduquizapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView question;
    RadioGroup options;
    Button btnNext;

    String[] questions = {"Capital of India?", "2 + 2 = ?"};
    String[][] answers = {
            {"Delhi", "Mumbai", "Chennai"},
            {"3", "4", "5"}
    };
    int[] correct = {0, 1};

    int index = 0, score = 0;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        question = findViewById(R.id.question);
        options = findViewById(R.id.options);
        btnNext = findViewById(R.id.btnNext);

        loadQuestion();

        btnNext.setOnClickListener(v -> {

            int selectedId = options.getCheckedRadioButtonId();

            // Prevent crash if no option selected
            if (selectedId == -1) {
                Toast.makeText(this,
                        getString(R.string.select_option),
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int selected = options.indexOfChild(findViewById(selectedId));

            if (selected == correct[index]) {
                score++;
            }

            index++;

            if (index < questions.length) {
                loadQuestion();
            } else {
                showResult();
            }
        });
    }

    void loadQuestion() {
        if (index >= questions.length) return;

        question.setText(questions[index]);

        RadioButton r1 = findViewById(R.id.opt1);
        RadioButton r2 = findViewById(R.id.opt2);
        RadioButton r3 = findViewById(R.id.opt3);

        r1.setText(answers[index][0]);
        r2.setText(answers[index][1]);
        r3.setText(answers[index][2]);

        options.clearCheck();
    }

    void showResult() {
        question.setText(
                getString(R.string.score_text, score, questions.length)
        );

        options.setVisibility(View.GONE);
        btnNext.setText(getString(R.string.finish));
    }
}