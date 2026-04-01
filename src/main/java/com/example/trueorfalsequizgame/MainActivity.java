package com.example.trueorfalsequizgame;

import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    TextView txtQuestion, txtScore, txtTimer;
    ProgressBar progressBar;
    Button btnTrue, btnFalse, btnRestart;

    int score = 0;
    int currentQuestion = 0;

    ArrayList<String> questions = new ArrayList<>();
    ArrayList<Boolean> answers = new ArrayList<>();

    CountDownTimer timer;
    int timeLeft = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtQuestion = findViewById(R.id.txtQuestion);
        txtScore = findViewById(R.id.txtScore);
        txtTimer = findViewById(R.id.txtTimer);
        progressBar = findViewById(R.id.progressBar);
        btnTrue = findViewById(R.id.btnTrue);
        btnFalse = findViewById(R.id.btnFalse);
        btnRestart = findViewById(R.id.btnRestart);

        setupQuestions();

        progressBar.setMax(questions.size());

        txtScore.setText("Score: 0");

        loadQuestion();
        startTimer();

        btnTrue.setOnClickListener(v -> checkAnswer(true));
        btnFalse.setOnClickListener(v -> checkAnswer(false));
        btnRestart.setOnClickListener(v -> restartGame());
    }

    private void setupQuestions() {
        questions.clear();
        answers.clear();

        questions.add("The sky is blue.");
        answers.add(true);

        questions.add("2 + 2 = 5.");
        answers.add(false);

        questions.add("The Earth is round.");
        answers.add(true);

        questions.add("Java is a programming language.");
        answers.add(true);

        questions.add("Fish can walk.");
        answers.add(false);

        questions.add("The sun rises in the west.");
        answers.add(false);

        questions.add("Water freezes at 0°C.");
        answers.add(true);

        questions.add("Humans can breathe underwater.");
        answers.add(false);

        questions.add("There are 24 hours in a day.");
        answers.add(true);

        questions.add("The moon is a planet.");
        answers.add(false);

        questions.add("Lightning is hotter than the sun.");
        answers.add(true);

        questions.add("A triangle has four sides.");
        answers.add(false);

        questions.add("Dogs are mammals.");
        answers.add(true);

        questions.add("The capital of the Philippines is Manila.");
        answers.add(true);

        questions.add("Gold is a liquid at room temperature.");
        answers.add(false);

        questions.add("An octopus has 8 arms.");
        answers.add(true);

        questions.add("Sound travels faster than light.");
        answers.add(false);

        questions.add("Mount Everest is the tallest mountain.");
        answers.add(true);

        questions.add("Plants produce oxygen.");
        answers.add(true);

        questions.add("Python is both a snake and programming language.");
        answers.add(true);

        // SHUFFLE
        ArrayList<Integer> indexList = new ArrayList<>();
        for (int i = 0; i < questions.size(); i++) {
            indexList.add(i);
        }
        Collections.shuffle(indexList);

        ArrayList<String> shuffledQ = new ArrayList<>();
        ArrayList<Boolean> shuffledA = new ArrayList<>();

        for (int i : indexList) {
            shuffledQ.add(questions.get(i));
            shuffledA.add(answers.get(i));
        }

        questions = shuffledQ;
        answers = shuffledA;
    }

    private void loadQuestion() {
        txtQuestion.setText(questions.get(currentQuestion));
        progressBar.setProgress(currentQuestion + 1);
        txtQuestion.setBackgroundColor(Color.WHITE);
    }

    private void checkAnswer(boolean userAnswer) {

        boolean correctAnswer = answers.get(currentQuestion);

        if (userAnswer == correctAnswer) {
            score++;
            txtQuestion.setBackgroundColor(Color.GREEN);
        } else {
            txtQuestion.setBackgroundColor(Color.RED);
            // Show correct answer
            txtQuestion.setText("Wrong! Correct Answer: " + correctAnswer);
        }

        txtScore.setText("Score: " + score);

        // Delay next question so user can see the correct answer
        txtQuestion.postDelayed(this::nextQuestion, 1500); // 1.5 seconds delay
    }

    private void nextQuestion() {
        if (currentQuestion < questions.size() - 1) {
            currentQuestion++;
            loadQuestion();
            resetTimer();
        } else {
            gameOver();
        }
    }

    private void startTimer() {
        timer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = (int) (millisUntilFinished / 1000);
                txtTimer.setText("Time: " + timeLeft);
            }

            @Override
            public void onFinish() {
                Toast.makeText(MainActivity.this, "Time's up!", Toast.LENGTH_SHORT).show();
                nextQuestion();
            }
        }.start();
    }

    private void resetTimer() {
        if (timer != null) timer.cancel();
        timeLeft = 10;
        startTimer();
    }

    private void gameOver() {

        if (timer != null) timer.cancel();

        txtQuestion.setText("Game Over!\nScore: " + score);

        btnTrue.setEnabled(false);
        btnFalse.setEnabled(false);
        btnRestart.setVisibility(View.VISIBLE);
    }

    private void restartGame() {

        score = 0;
        currentQuestion = 0;

        btnTrue.setEnabled(true);
        btnFalse.setEnabled(true);
        btnRestart.setVisibility(View.GONE);

        setupQuestions();

        txtScore.setText("Score: 0");

        loadQuestion();
        resetTimer();
    }
}