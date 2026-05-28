package model;

import java.io.Serializable;

public class InterviewQuestion implements Serializable {

    private int id;
    private String question;
    private String company;
    private String difficulty;
    private boolean solved;

    public InterviewQuestion(int id,
                             String question,
                             String company,
                             String difficulty) {

        this.id = id;
        this.question = question;
        this.company = company;
        this.difficulty = difficulty;
        this.solved = false;
    }

    public int getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public String getCompany() {
        return company;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isSolved() {
        return solved;
    }

    public void markSolved() {
        solved = true;
    }

    @Override
    public String toString() {

        return "\nID: " + id +
                "\nQuestion: " + question +
                "\nCompany: " + company +
                "\nDifficulty: " + difficulty +
                "\nSolved: " + solved;
    }
}