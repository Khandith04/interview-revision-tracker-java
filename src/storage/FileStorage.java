package storage;

import model.Topic;

import java.io.*;
import java.util.ArrayList;

public class FileStorage {

    private static final String FILE_NAME = "topics.dat";

    public static void saveTopics(ArrayList<Topic> topics) {

        try(ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_NAME))) {

            oos.writeObject(topics);

        } catch(Exception e) {
            System.out.println("Error saving data.");
        }
    }

    public static ArrayList<Topic> loadTopics() {

        try(ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream(FILE_NAME))) {

            return (ArrayList<Topic>) ois.readObject();

        } catch(Exception e) {
            return new ArrayList<>();
        }
    }
}