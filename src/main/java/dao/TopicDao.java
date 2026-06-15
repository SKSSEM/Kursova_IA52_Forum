package dao;

import java.util.ArrayList;
import java.util.List;
import model.Message;
import model.Topic;

public class TopicDao {
    private static List<Topic> topicsDB = new ArrayList<>();

    static {
        Topic t1 = new Topic(1, "Обговорення курсових проєктів", "Oleg");
        t1.getMessages().add(new Message(1, "Хто вже почав робити?", "Vladyk"));
        t1.getMessages().add(new Message(2, "Я ще тільки читаю вимоги...", "Danechka"));
        topicsDB.add(t1);
    }

    public List<Topic> findAll() {
        return topicsDB;
    }

    public Topic findById(int id) {
        for (Topic t : topicsDB) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public void save(Topic topic) {
        topic.setId(topicsDB.size() + 1);
        topicsDB.add(topic);
        System.out.println("Система: Створено нову тему - " + topic.getTitle());
    }

    public void addMessageToTopic(int topicId, Message message) {
        Topic topic = findById(topicId);
        if (topic != null) {
            topic.getMessages().add(message);
            System.out.println("Система: Додано нове повідомлення в тему ID " + topicId);
        }
    }

    public void deleteTopic(int id) {
        topicsDB.removeIf(topic -> topic.getId() == id);
        System.out.println("Система: Тему з ID " + id + " було видалено.");
    }
}