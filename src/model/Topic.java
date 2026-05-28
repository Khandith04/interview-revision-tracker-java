package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Topic implements Serializable {

    private int id;
    private String topicName;
    private String category;
    private String difficulty;
    private boolean completed;
    private LocalDate lastRevised;

    public Topic(int id, String topicName, String category,
                 String difficulty) {

        this.id = id;
        this.topicName = topicName;
        this.category = category;
        this.difficulty = difficulty;
        this.completed = false;
        this.lastRevised = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public String getTopicName() {
        return topicName;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDate getLastRevised() {
        return lastRevised;
    }

    public void markRevised() {
        this.completed = true;
        this.lastRevised = LocalDate.now();
    }

    @Override
    public String toString() {
        return "\nID: " + id +
                "\nTopic: " + topicName +
                "\nCategory: " + category +
                "\nDifficulty: " + difficulty +
                "\nCompleted: " + completed +
                "\nLast Revised: " + lastRevised;
    }
}