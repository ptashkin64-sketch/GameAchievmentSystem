package com.example.gameachievementsystem;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private EditText nameInput;

    private TextView avatarText;
    private TextView statusText;
    private TextView pointsText;

    private SharedPreferences preferences;

    private String selectedAvatar = "👤";

    private int points = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        preferences = getSharedPreferences("GameData", MODE_PRIVATE);

        nameInput = findViewById(R.id.nameInput);

        avatarText = findViewById(R.id.avatarText);
        statusText = findViewById(R.id.statusText);
        pointsText = findViewById(R.id.pointsText);

        Button saveButton = findViewById(R.id.saveButton);
        Button backButton = findViewById(R.id.backButton);

        TextView avatar1 = findViewById(R.id.avatar1);
        TextView avatar2 = findViewById(R.id.avatar2);
        TextView avatar3 = findViewById(R.id.avatar3);

        points = preferences.getInt(
                "points",
                getIntent().getIntExtra("points", 0)
        );

        String defaultName = getIntent().getStringExtra("userName");

        if (defaultName == null || defaultName.isEmpty()) {
            defaultName = "Игрок";
        }

        String savedName = preferences.getString("userName", defaultName);
        selectedAvatar = preferences.getString("avatar", "👤");

        nameInput.setText(savedName);
        avatarText.setText(selectedAvatar);

        updateProfileInfo();

        avatar1.setOnClickListener(v -> selectAvatar("👤"));
        avatar2.setOnClickListener(v -> selectAvatar("😎"));
        avatar3.setOnClickListener(v -> selectAvatar("🧑‍💻"));

        saveButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString().trim();

            if (name.isEmpty()) {
                nameInput.setError("Введите имя");
                return;
            }

            preferences.edit()
                    .putString("userName", name)
                    .putString("avatar", selectedAvatar)
                    .putInt("points", points)
                    .apply();

            Toast.makeText(
                    ProfileActivity.this,
                    "Профиль успешно сохранён",
                    Toast.LENGTH_SHORT
            ).show();
        });

        backButton.setOnClickListener(v -> finish());
    }

    private void selectAvatar(String avatar) {
        selectedAvatar = avatar;
        avatarText.setText(avatar);
    }

    private void updateProfileInfo() {

        pointsText.setText("Очки: " + points);

        if (points < 100) {
            statusText.setText("Статус: Новичок");
        } else if (points < 300) {
            statusText.setText("Статус: Ученик");
        } else if (points < 600) {
            statusText.setText("Статус: Профессионал");
        } else {
            statusText.setText("Статус: Мастер");
        }
    }
}
