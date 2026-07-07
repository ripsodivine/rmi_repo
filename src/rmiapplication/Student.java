package rmiapplication;
import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private String course;
    private int score;
    private String email;

    public Student(int id, String name, String course, int score, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.score = score;
        this.email = email;
    }

    // Getters — needed so JavaFX/client code can read the fields
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getScore() { return score; }
    public String getEmail() { return email; }

    // Controls how the student prints inside the JavaFX ListView
    @Override
    public String toString() {
        return id + " | " + name + " | " + course + " | " + score + " | " + email;
    }
}