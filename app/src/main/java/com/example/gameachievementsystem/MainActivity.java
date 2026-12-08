package com.example.gameachievementsystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView userName;
    private TextView userStatus;
    private TextView pointsText;
    private TextView lastAchievement;
    private TextView levelText;

    private TextView profileButton;

    private TextView sqlButton;
    private TextView csharpButton;
    private TextView unityButton;
    private TextView backendButton;
    private TextView allAchievementsButton;

    private SharedPreferences preferences;

    private int points = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences("GameData", MODE_PRIVATE);

        userName = findViewById(R.id.userName);
        userStatus = findViewById(R.id.userStatus);
        pointsText = findViewById(R.id.pointsText);
        lastAchievement = findViewById(R.id.lastAchievement);
        levelText = findViewById(R.id.levelText);

        profileButton = findViewById(R.id.profileButton);

        sqlButton = findViewById(R.id.sqlButton);
        csharpButton = findViewById(R.id.csharpButton);
        unityButton = findViewById(R.id.unityButton);
        backendButton = findViewById(R.id.backendButton);

        allAchievementsButton = findViewById(R.id.allAchievementsButton);

        points = preferences.getInt("points", 0);

        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra("userName", userName.getText().toString());
            intent.putExtra("points", points);
            startActivity(intent);
        });

        sqlButton.setOnClickListener(v ->
                openCategory("SQL: Базы данных", 25));

        csharpButton.setOnClickListener(v ->
                openCategory("C#: Основы программирования", 25));

        unityButton.setOnClickListener(v ->
                openCategory("Unity: Игровой движок", 32));

        backendButton.setOnClickListener(v ->
                openCategory("Backend: Основы", 15));

        allAchievementsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AllAchievementsActivity.class);
            startActivity(intent);
        });

        updateProfile();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null && userName != null) {
            points = preferences.getInt("points", 0);
            updateProfile();
        }
    }

    private void updateProfile() {

        String savedName = preferences.getString("userName", "Игрок");
        String savedAvatar = preferences.getString("avatar", "👤");

        userName.setText(savedName);
        profileButton.setText(savedAvatar);

        pointsText.setText("Очков: " + points);
        int sqlCompleted = countCompleted(
                AchievementRepository.getSqlAchievements(),
                "SQL: Базы данных"
        );

        int csharpCompleted = countCompleted(
                AchievementRepository.getCSharpAchievements(),
                "C#: Основы программирования"
        );

        int unityCompleted = countCompleted(
                AchievementRepository.getUnityAchievements(),
                "Unity: Игровой движок"
        );

        int backendCompleted = countCompleted(
                AchievementRepository.getBackendAchievements(),
                "Backend: Основы"
        );

        sqlButton.setText(
                "SQL: Базы данных\n\n\n\nПолучено: " + sqlCompleted + "/25"
        );

        csharpButton.setText(
                "C#: Основы программирования\n\n\nПолучено: " + csharpCompleted + "/25"
        );

        unityButton.setText(
                "Unity: Движок\n\n\n\nПолучено: " + unityCompleted + "/32"
        );

        backendButton.setText(
                "Backend: Основы\n\n\n\nПолучено: " + backendCompleted + "/15"
        );

        if (points < 100) {
            userStatus.setText("Статус: Новичок");
            levelText.setText("Уровень: Лёгкий");
        } else if (points < 300) {
            userStatus.setText("Статус: Ученик");
            levelText.setText("Уровень: Средний");
        } else if (points < 600) {
            userStatus.setText("Статус: Профессионал");
            levelText.setText("Уровень: Продвинутый");
        } else {
            userStatus.setText("Статус: Мастер");
            levelText.setText("Уровень: Эксперт");
        }

        String achievement = preferences.getString(
                "lastAchievement",
                "Пока отсутствует"
        );

        lastAchievement.setText(
                "Последнее полученное достижение:\n" + achievement
        );
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void openCategory(String name, int total) {

        Intent intent = new Intent(
                MainActivity.this,
                AchievementCategoryActivity.class
        );

        intent.putExtra("categoryName", name);
        intent.putExtra("totalAchievements", total);

        startActivity(intent);
    }
    private int countCompleted(List<Achievement> achievements, String categoryName) {
        int count = 0;

        for (int i = 0; i < achievements.size(); i++) {
            Achievement achievement = achievements.get(i);

            boolean completed = preferences.getBoolean(
                    "achievement_" + achievement.getId(),
                    preferences.getBoolean(
                            "achievement_" + categoryName + "_" + i,
                            false
                    )
            );

            if (completed) {
                count++;
            }
        }

        return count;
    }
}