package com.example.gameachievementsystem;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AllAchievementsActivity extends AppCompatActivity {

    private SharedPreferences preferences;
    private LinearLayout achievementsContainer;
    private TextView progressText;
    private Spinner categorySpinner;
    private List<Achievement> allAchievements;

    private final String[] categories = {
            "Все категории", "SQL", "C#", "Unity", "Backend"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_achievements);

        preferences = getSharedPreferences("GameData", MODE_PRIVATE);
        achievementsContainer = findViewById(R.id.allAchievementsContainer);
        progressText = findViewById(R.id.allAchievementsProgress);
        categorySpinner = findViewById(R.id.categorySpinner);

        allAchievements = AchievementRepository.getAllAchievements();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                showAchievements(categories[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        findViewById(R.id.allAchievementsBackButton).setOnClickListener(v -> finish());
        updateProgress();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (allAchievements != null) {
            updateProgress();
            showAchievements(categorySpinner.getSelectedItem() == null
                    ? "Все категории"
                    : categorySpinner.getSelectedItem().toString());
        }
    }

    private void updateProgress() {
        int completed = 0;
        for (Achievement achievement : allAchievements) {
            if (isCompleted(achievement)) {
                completed++;
            }
        }

        progressText.setText("Получено достижений: " + completed + " / " + allAchievements.size()
                + "   (" + (allAchievements.isEmpty() ? 0 : completed * 100 / allAchievements.size()) + "%)");
    }

    private void showAchievements(String selectedCategory) {
        achievementsContainer.removeAllViews();

        for (Achievement achievement : allAchievements) {
            String category = getCategory(achievement);
            if (!selectedCategory.equals("Все категории") && !selectedCategory.equals(category)) {
                continue;
            }

            boolean completed = isCompleted(achievement);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(16, 14, 16, 14);

            GradientDrawable background = new GradientDrawable();
            background.setColor(Color.rgb(214, 214, 214));
            background.setCornerRadius(12);
            card.setBackground(background);

            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(12, 8, 12, 8);
            card.setLayoutParams(cardParams);

            TextView title = new TextView(this);
            title.setText(achievement.getTitle());
            title.setTextColor(Color.BLACK);
            title.setTextSize(18);
            title.setTypeface(null, Typeface.BOLD);

            TextView categoryText = new TextView(this);
            categoryText.setText(category + " • " + achievement.getDifficulty());
            categoryText.setTextColor(Color.DKGRAY);
            categoryText.setTextSize(13);
            categoryText.setPadding(0, 5, 0, 5);

            TextView description = new TextView(this);
            description.setText(achievement.getDescription());
            description.setTextColor(Color.rgb(55, 55, 55));
            description.setTextSize(14);

            TextView status = new TextView(this);
            status.setText(completed ? "🏆 Достижение получено" : "🔒 Достижение не получено");
            status.setTextColor(completed ? Color.rgb(27, 120, 55) : Color.rgb(150, 45, 45));
            status.setTextSize(14);
            status.setTypeface(null, Typeface.BOLD);
            status.setPadding(0, 8, 0, 0);

            TextView points = new TextView(this);
            points.setText("Награда: " + achievement.getPoints() + " очков");
            points.setTextColor(Color.DKGRAY);
            points.setTextSize(13);
            points.setPadding(0, 5, 0, 0);

            card.addView(title);
            card.addView(categoryText);
            card.addView(description);
            card.addView(status);
            card.addView(points);

            achievementsContainer.addView(card);
        }

        if (achievementsContainer.getChildCount() == 0) {
            TextView empty = new TextView(this);
            empty.setText("В этой категории пока нет достижений.");
            empty.setTextColor(Color.WHITE);
            empty.setTextSize(16);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(20, 30, 20, 30);
            achievementsContainer.addView(empty);
        }
    }

    private boolean isCompleted(Achievement achievement) {
        return preferences.getBoolean("achievement_" + achievement.getId(), false);
    }

    private String getCategory(Achievement achievement) {
        String id = achievement.getId();
        if (id.startsWith("sql_")) return "SQL";
        if (id.startsWith("csharp_")) return "C#";
        if (id.startsWith("unity_")) return "Unity";
        if (id.startsWith("backend_")) return "Backend";
        return "Другое";
    }
}