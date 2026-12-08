
package com.example.gameachievementsystem;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AchievementActivity extends AppCompatActivity {

    private TextView statusText;
    private TextView popupText;
    private TextView questionText;

    private RadioGroup answersGroup;
    private EditText answerInput;
    private Button actionButton;

    private SharedPreferences preferences;

    private Achievement achievement;

    private String achievementId;
    private String achievementName;
    private String achievementKey;

    private int achievementIndex;
    private int points;

    private boolean completed;

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievement);

        preferences = getSharedPreferences("GameData", MODE_PRIVATE);

        achievementId = getIntent().getStringExtra("achievementId");
        achievementName = getIntent().getStringExtra("achievementName");

        achievementIndex = getIntent().getIntExtra(
                "achievementIndex",
                0
        );

        if (achievementId == null) {
            Toast.makeText(
                    this,
                    "Не удалось определить достижение",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        achievement = AchievementRepository.getAchievementById(
                achievementId
        );

        if (achievement == null) {
            Toast.makeText(
                    this,
                    "Достижение не найдено в репозитории",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        achievementName = achievement.getTitle();
        achievementKey = "achievement_" + achievement.getId();
        points = achievement.getPoints();

        TextView title = findViewById(R.id.achievementTitle);
        TextView nameText = findViewById(R.id.achievementName);
        TextView difficultyText = findViewById(R.id.difficultyText);
        TextView objectiveText = findViewById(R.id.objectiveText);

        statusText = findViewById(R.id.statusText);
        questionText = findViewById(R.id.questionText);

        answersGroup = findViewById(R.id.answersGroup);
        answerInput = findViewById(R.id.answerInput);

        actionButton = findViewById(R.id.actionButton);
        popupText = findViewById(R.id.popupText);

        Button exitButton = findViewById(R.id.exitButton);

        title.setText("Система игровых достижений");
        nameText.setText(achievementName);

        difficultyText.setText(
                "Уровень: " + achievement.getDifficulty()
        );

        objectiveText.setText(
                "Цель: " + achievement.getDescription()
        );

        boolean oldCompleted = preferences.getBoolean(
                "achievement_" + getIntent().getStringExtra("categoryName")
                        + "_" + achievementIndex,
                false
        );

        completed = preferences.getBoolean(
                achievementKey,
                oldCompleted
        );

        createQuestion();
        updateStatus();

        actionButton.setOnClickListener(v -> checkAnswer());

        exitButton.setOnClickListener(v -> finish());
    }

    private void createQuestion() {

        answersGroup.removeAllViews();
        answerInput.setText("");

        String taskType = achievement.getTaskType();

        questionText.setText(achievement.getQuestion());

        answersGroup.setVisibility(View.GONE);
        answerInput.setVisibility(View.GONE);

        if ("TEST".equals(taskType)) {

            answersGroup.setVisibility(View.VISIBLE);

            for (int i = 0; i < achievement.getOptions().size(); i++) {

                RadioButton radioButton = new RadioButton(this);

                radioButton.setId(100 + i);
                radioButton.setText(
                        achievement.getOptions().get(i)
                );

                radioButton.setTextColor(Color.BLACK);
                radioButton.setTextSize(15);
                radioButton.setPadding(5, 12, 5, 12);

                answersGroup.addView(radioButton);
            }

        } else if ("TEXT".equals(taskType)) {

            answerInput.setVisibility(View.VISIBLE);
            answerInput.setHint("Введите текстовый ответ");
            answerInput.setInputType(InputType.TYPE_CLASS_TEXT
                    | InputType.TYPE_TEXT_FLAG_MULTI_LINE);

        } else if ("NUMBER".equals(taskType)) {

            answerInput.setVisibility(View.VISIBLE);
            answerInput.setHint("Введите число");
            answerInput.setInputType(
                    InputType.TYPE_CLASS_NUMBER
                            | InputType.TYPE_NUMBER_FLAG_SIGNED
                            | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );

        } else if ("PRACTICE".equals(taskType)) {

            questionText.setText(
                    achievement.getQuestion()
                            + "\n\nВыполните задание самостоятельно, "
                            + "затем нажмите кнопку подтверждения."
            );

            actionButton.setText("Я ВЫПОЛНИЛ ЗАДАНИЕ");
        }
    }

    private void checkAnswer() {

        String taskType = achievement.getTaskType();

        if ("PRACTICE".equals(taskType)) {
            completeAchievement();
            return;
        }

        boolean correct = false;

        if ("TEST".equals(taskType)) {

            int selectedId = answersGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        this,
                        "Выберите ответ",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            RadioButton selectedButton =
                    findViewById(selectedId);

            String selectedAnswer =
                    selectedButton.getText().toString();

            correct = normalize(selectedAnswer).equals(
                    normalize(achievement.getCorrectAnswer())
            );

        } else if ("TEXT".equals(taskType)
                || "NUMBER".equals(taskType)) {

            String userAnswer = answerInput.getText()
                    .toString()
                    .trim();

            if (userAnswer.isEmpty()) {
                answerInput.setError("Введите ответ");
                return;
            }

            correct = normalize(userAnswer).equals(
                    normalize(achievement.getCorrectAnswer())
            );
        }

        if (correct) {
            completeAchievement();
        } else {
            statusText.setText("Достижение не получено");
            statusText.setBackgroundColor(Color.rgb(220, 30, 30));
            statusText.setTextColor(Color.WHITE);

            Toast.makeText(
                    this,
                    "Неправильный ответ. Попробуйте ещё раз!",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private String normalize(String value) {

        if (value == null) {
            return "";
        }

        return value.trim()
                .replaceAll("\\s+", " ")
                .toLowerCase();
    }

    private void completeAchievement() {

        if (!completed) {

            completed = true;

            int totalPoints = preferences.getInt("points", 0);
            totalPoints += points;

            preferences.edit()
                    .putBoolean(achievementKey, true)
                    .putInt("points", totalPoints)
                    .putString("lastAchievement", achievementName)
                    .apply();
        }

        updateStatus();
        showAchievementPopup();
    }

    private void updateStatus() {

        if (completed) {

            statusText.setText("Достижение получено");
            statusText.setBackgroundColor(Color.rgb(0, 200, 30));
            statusText.setTextColor(Color.WHITE);

            actionButton.setText("ВЫПОЛНИТЬ ЕЩЁ РАЗ");

        } else {

            statusText.setText("Достижение не получено");
            statusText.setBackgroundColor(Color.rgb(220, 30, 30));
            statusText.setTextColor(Color.WHITE);

            if ("PRACTICE".equals(achievement.getTaskType())) {
                actionButton.setText("Я ВЫПОЛНИЛ ЗАДАНИЕ");
            } else {
                actionButton.setText("ВЫПОЛНИТЬ");
            }
        }
    }

    private void showAchievementPopup() {

        popupText.setText(
                "🏆 ДОСТИЖЕНИЕ РАЗБЛОКИРОВАНО\n"
                        + achievementName + "   +" + points + " G"
        );

        popupText.setVisibility(View.VISIBLE);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.rgb(35, 35, 35));
        background.setCornerRadius(35);
        background.setStroke(2, Color.rgb(130, 130, 130));

        popupText.setBackground(background);

        handler.removeCallbacksAndMessages(null);

        handler.postDelayed(
                () -> popupText.setVisibility(View.GONE),
                4500
        );
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
