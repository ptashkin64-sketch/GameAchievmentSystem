package com.example.gameachievementsystem;

import java.util.List;

public class Achievement {

    private String id;
    private String title;
    private String description;
    private String difficulty;
    private String taskType;
    private String question;
    private List<String> options;
    private String correctAnswer;
    private int points;

    public Achievement(
            String id,
            String title,
            String description,
            String difficulty,
            String taskType,
            String question,
            List<String> options,
            String correctAnswer,
            int points
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.taskType = taskType;
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.points = points;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getTaskType() {
        return taskType;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public int getPoints() {
        return points;
    }
}
