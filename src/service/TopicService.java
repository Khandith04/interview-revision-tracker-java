package service;

import model.Topic;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class TopicService {

    private ArrayList<Topic> topics = new ArrayList<>();

    public void addTopic(Topic topic) {
        topics.add(topic);
        System.out.println("Topic added successfully!");
    }

    public void viewTopics() {

        if(topics.isEmpty()) {
            System.out.println("No topics found.");
            return;
        }

        for(Topic topic : topics) {
            System.out.println(topic);
        }
    }

    public void deleteTopic(int id) {

        boolean removed =
                topics.removeIf(topic -> topic.getId() == id);

        if(removed) {
            System.out.println("Topic deleted.");
        } else {
            System.out.println("Topic not found.");
        }
    }

    public void markTopicRevised(int id) {

        for(Topic topic : topics) {

            if(topic.getId() == id) {
                topic.markRevised();
                System.out.println("Topic marked revised.");
                return;
            }
        }

        System.out.println("Topic not found.");
    }

    public void showPendingRevisions() {

        LocalDate today = LocalDate.now();

        for(Topic topic : topics) {

            long days =
                    ChronoUnit.DAYS.between(
                            topic.getLastRevised(),
                            today
                    );

            if(days >= 7) {
                System.out.println(topic);
            }
        }
    }

    public ArrayList<Topic> getTopics() {
        return topics;
    }

    public void setTopics(ArrayList<Topic> topics) {
        this.topics = topics;
    }
}