package com.v2v.gradecalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText scoreInput;
    Button addButton, calculateButton;
    TextView resultText;
    ListView listView;
    ArrayList<Integer> scores = new ArrayList<>();
    ArrayAdapter<Integer> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        scoreInput = findViewById(R.id.scoreInput);
        addButton = findViewById(R.id.addButton);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);
        listView = findViewById(R.id.scoreList);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, scores);
        listView.setAdapter(adapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String scoreStr = scoreInput.getText().toString();
                if (!scoreStr.isEmpty()) {
                    int score = Integer.parseInt(scoreStr);
                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                        adapter.notifyDataSetChanged();
                        scoreInput.setText("");
                    } else {
                        Toast.makeText(MainActivity.this, "Enter a score between 0 and 100", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (scores.size() == 0) {
                    resultText.setText("Please add scores first.");
                    return;
                }

                int sum = 0;
                for (int score : scores) {
                    sum += score;
                }

                double average = sum / (double) scores.size();
                double gpa = calculateGPA(average);
                String letter = calculateLetterGrade(average);

                String result = "Average Score: " + average +
                        "\nGPA: " + gpa +
                        "\nLetter Grade: " + letter;
                resultText.setText(result);
            }
        });
    }

    private double calculateGPA(double average) {
        if (average >= 90) return 4.0;
        else if (average >= 80) return 3.0;
        else if (average >= 70) return 2.0;
        else if (average >= 60) return 1.0;
        else return 0.0;
    }

    private String calculateLetterGrade(double average) {
        if (average >= 90) return "A";
        else if (average >= 80) return "B";
        else if (average >= 70) return "C";
        else if (average >= 60) return "D";
        else return "F";
    }
}
