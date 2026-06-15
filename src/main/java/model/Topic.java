package model;

import java.util.ArrayList;
import java.util.List;

public class Topic {
    private int id;
    private String title;
    private String authorName;
    private List<Message> messages;

    public Topic(int id, String title, String authorName) {
        this.id = id;
        this.title = title;
        this.authorName = authorName;
        this.messages = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getAuthorName() { return authorName; }
    public List<Message> getMessages() { return messages; }
}