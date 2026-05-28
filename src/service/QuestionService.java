package service;

import model.InterviewQuestion;

import java.util.ArrayList;

public class QuestionService {

    private ArrayList<InterviewQuestion> questions =
            new ArrayList<>();


    // Add Question
    public void addQuestion(InterviewQuestion question) {

        questions.add(question);

        System.out.println("Question added successfully!");
    }


    // View Questions
    public void viewQuestions() {

        if(questions.isEmpty()) {

            System.out.println("No questions found.");
            return;
        }

        for(InterviewQuestion question : questions) {

            System.out.println(question);
        }
    }


    // Delete Question
    public void deleteQuestion(int id) {

        boolean removed =
                questions.removeIf(
                        question -> question.getId() == id
                );

        if(removed) {

            System.out.println("Question deleted.");
        }
        else {

            System.out.println("Question not found.");
        }
    }


    // Mark Solved
    public void markSolved(int id) {

        for(InterviewQuestion question : questions) {

            if(question.getId() == id) {

                question.markSolved();

                System.out.println("Question marked solved.");

                return;
            }
        }

        System.out.println("Question not found.");
    }


    // Getter
    public ArrayList<InterviewQuestion> getQuestions() {

        return questions;
    }


    // Setter
    public void setQuestions(
            ArrayList<InterviewQuestion> questions) {

        this.questions = questions;
    }
}