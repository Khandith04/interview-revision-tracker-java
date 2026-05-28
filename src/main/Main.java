package main;

import model.Topic;
import service.TopicService;
import storage.FileStorage;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TopicService service = new TopicService();

        service.setTopics(FileStorage.loadTopics());

        while(true) {

            System.out.println("\n===== Interview Revision Tracker =====");

            System.out.println("1. Add Topic");
            System.out.println("2. View Topics");
            System.out.println("3. Delete Topic");
            System.out.println("4. Mark Revised");
            System.out.println("5. Pending Revisions");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Topic Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Difficulty: ");
                    String difficulty = sc.nextLine();

                    Topic topic =
                            new Topic(id, name,
                                    category, difficulty);

                    service.addTopic(topic);

                    FileStorage.saveTopics(service.getTopics());

                    break;

                case 2:

                    service.viewTopics();
                    break;

                case 3:

                    System.out.print("Enter ID to delete: ");

                    int deleteId = sc.nextInt();

                    service.deleteTopic(deleteId);

                    FileStorage.saveTopics(service.getTopics());

                    break;

                case 4:

                    System.out.print("Enter ID to revise: ");

                    int reviseId = sc.nextInt();

                    service.markTopicRevised(reviseId);

                    FileStorage.saveTopics(service.getTopics());

                    break;

                case 5:

                    service.showPendingRevisions();

                    break;

                case 6:

                    System.out.println("Exiting...");
                    return;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}