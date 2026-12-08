package com.example.gameachievementsystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AchievementCategoryActivity extends AppCompatActivity {

    private LinearLayout achievementsContainer;
    private TextView categoryInfo;

    private SharedPreferences preferences;

    private String categoryName;
    private int totalAchievements;

    private List<Achievement> achievements = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        preferences = getSharedPreferences("GameData", MODE_PRIVATE);

        categoryName = getIntent().getStringExtra("categoryName");
        totalAchievements = getIntent().getIntExtra("totalAchievements", 0);

        if (categoryName == null) {
            categoryName = "Категория";
        }

        TextView title = findViewById(R.id.categoryTitle);
        categoryInfo = findViewById(R.id.categoryInfo);
        achievementsContainer = findViewById(R.id.achievementsContainer);

        Button exitButton = findViewById(R.id.exitButton);

        title.setText(categoryName);

        loadAchievements();
        createAchievementCards();
        updateCategoryInfo();

        exitButton.setOnClickListener(v -> finish());
    }




    private void loadAchievements() {
        achievements.clear();

        if (categoryName.startsWith("C#")) {
            achievements.addAll(AchievementRepository.getCSharpAchievements());
        } else if (categoryName.startsWith("SQL")) {
            achievements.addAll(AchievementRepository.getSqlAchievements());
        } else if (categoryName.startsWith("Unity")) {
            achievements.addAll(AchievementRepository.getUnityAchievements());
        } else if (categoryName.startsWith("Backend")) {
            achievements.addAll(AchievementRepository.getBackendAchievements());
        }

        if (!achievements.isEmpty()) {
            totalAchievements = achievements.size();
        }
    }



    private void createAchievementCards() {

        achievementsContainer.removeAllViews();

        if (achievements.isEmpty()) {

            TextView emptyText = new TextView(this);
            emptyText.setText(
                    "Задания этой категории пока не подключены."
            );
            emptyText.setTextColor(Color.WHITE);
            emptyText.setTextSize(16);
            emptyText.setGravity(Gravity.CENTER);
            emptyText.setPadding(20, 40, 20, 40);

            achievementsContainer.addView(emptyText);
            return;
        }

        for (int i = 0; i < achievements.size(); i++) {

            Achievement achievement = achievements.get(i);

            String key = "achievement_" + achievement.getId();

            boolean completed = preferences.getBoolean(
                    key,
                    preferences.getBoolean(
                            "achievement_" + categoryName + "_" + i,
                            false
                    )
            );

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setPadding(10, 12, 10, 12);

            GradientDrawable cardBackground = new GradientDrawable();
            cardBackground.setColor(Color.rgb(214, 214, 214));
            cardBackground.setCornerRadius(5);
            card.setBackground(cardBackground);

            LinearLayout.LayoutParams cardParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            cardParams.setMargins(10, 10, 10, 10);
            card.setLayoutParams(cardParams);

            TextView avatar = new TextView(this);
            avatar.setText(completed ? "🏆" : "🔒");
            avatar.setTextSize(27);
            avatar.setGravity(Gravity.CENTER);

            GradientDrawable avatarBackground = new GradientDrawable();
            avatarBackground.setColor(Color.BLACK);
            avatarBackground.setShape(GradientDrawable.OVAL);
            avatar.setBackground(avatarBackground);

            LinearLayout.LayoutParams avatarParams =
                    new LinearLayout.LayoutParams(65, 65);

            avatarParams.setMargins(0, 0, 10, 0);
            card.addView(avatar, avatarParams);

            LinearLayout information = new LinearLayout(this);
            information.setOrientation(LinearLayout.VERTICAL);

            LinearLayout.LayoutParams informationParams =
                    new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            1
                    );

            card.addView(information, informationParams);

            TextView name = new TextView(this);
            name.setText(achievement.getTitle());
            name.setTextColor(Color.BLACK);
            name.setTextSize(14);
            name.setTypeface(null, Typeface.BOLD);

            information.addView(name);

            TextView description = new TextView(this);
            description.setText(achievement.getDescription());
            description.setTextColor(Color.DKGRAY);
            description.setTextSize(12);

            information.addView(description);

            TextView difficulty = new TextView(this);
            difficulty.setText(
                    "Уровень: " + achievement.getDifficulty()
            );
            difficulty.setTextColor(Color.BLACK);
            difficulty.setTextSize(12);

            information.addView(difficulty);

            Button statusButton = new Button(this);
            statusButton.setText(
                    completed
                            ? "Достижение получено"
                            : "Достижение не получено"
            );

            statusButton.setTextColor(Color.WHITE);
            statusButton.setTextSize(9);
            statusButton.setAllCaps(false);

            statusButton.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            completed
                                    ? Color.rgb(0, 190, 40)
                                    : Color.rgb(220, 30, 30)
                    )
            );

            LinearLayout.LayoutParams statusParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            45
                    );

            statusParams.setMargins(0, 5, 0, 0);
            information.addView(statusButton, statusParams);

            statusButton.setOnClickListener(v ->
                    openAchievement(achievement)
            );

            card.setOnClickListener(v ->
                    openAchievement(achievement)
            );

            achievementsContainer.addView(card);
        }
    }


    private void openAchievement(Achievement achievement) {

        Intent intent = new Intent(
                AchievementCategoryActivity.this,
                AchievementActivity.class
        );

        intent.putExtra("categoryName", categoryName);
        intent.putExtra("achievementId", achievement.getId());
        intent.putExtra("achievementName", achievement.getTitle());
        intent.putExtra("difficulty", achievement.getDifficulty());

        intent.putExtra(
                "achievementIndex",
                achievements.indexOf(achievement)
        );

        startActivity(intent);
    }


    private void updateCategoryInfo() {

        int completedCount = 0;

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
                completedCount++;
            }
        }

        String lastAchievement = preferences.getString(
                "lastAchievement",
                "пока отсутствует"
        );

        categoryInfo.setText(
                "Получено: " + completedCount + "/" + totalAchievements +
                        "\nПоследнее достижение: " + lastAchievement
        );
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null && achievementsContainer != null) {
            loadAchievements();
            createAchievementCards();
            updateCategoryInfo();
        }
    }
}
