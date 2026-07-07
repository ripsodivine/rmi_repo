// Name: Harshvir | Student Number: 171599 | Date: May 2026
package rmiapplication;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class HelloClientFx extends Application {

    private TextArea messageLog;
    private HelloInterface stub;
    private ListView<String> studentList;

    // Input fields for adding a student
    private TextField idField;
    private TextField nameField;
    private TextField courseField;
    private TextField scoreField;
    private TextField emailField;

    @Override
    public void start(Stage stage) throws Exception {
//Registry registry = LocateRegistry.getRegistry("PERSON_A_IP", 1099);
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        stub = (HelloInterface) registry.lookup("HelloService");

        // Title
        Label titleLabel = new Label("RMI JavaFX Client");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Message log
        messageLog = new TextArea();
        messageLog.setEditable(false);
        messageLog.setPrefHeight(100);
        messageLog.appendText(stub.sayHello() + "\n");

        // Input field for echo
        Label inputLabel = new Label("Type a message:");
        TextField inputField = new TextField();
        inputField.setPromptText("Type here and press Send...");

        Button sendBtn = new Button("Send");
        sendBtn.setStyle("-fx-background-color: #0078d4; -fx-text-fill: white;");
        sendBtn.setPrefWidth(100);

        sendBtn.setOnAction(e -> {
            String userText = inputField.getText().trim();
            if (!userText.isEmpty()) {
                try {
                    String response = stub.echoMessage(userText);
                    messageLog.appendText(response + "\n");
                    inputField.clear();
                } catch (Exception ex) {
                    messageLog.appendText("Error: " + ex.getMessage() + "\n");
                }
            }
        });

        inputField.setOnAction(e -> sendBtn.fire());

        // Student list section
        Label studentLabel = new Label("Student Records:");
        studentLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        studentList = new ListView<>();
        studentList.setPrefHeight(150);

        Button loadBtn = new Button("Load Students");
        loadBtn.setStyle("-fx-background-color: #107c10; -fx-text-fill: white;");
        loadBtn.setPrefWidth(150);

        loadBtn.setOnAction(e -> loadStudents());

        // Add Student Form
        Label addLabel = new Label("Add New Student:");
        addLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        // Form grid
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);

        idField     = new TextField();
        nameField   = new TextField();
        courseField = new TextField();
        scoreField  = new TextField();
        emailField  = new TextField();

        idField.setPromptText("ID e.g. 4");
        nameField.setPromptText("Name");
        courseField.setPromptText("Course e.g. BBIT");
        scoreField.setPromptText("Score e.g. 88");
        emailField.setPromptText("Email");

        grid.add(new Label("ID:"),     0, 0); grid.add(idField,     1, 0);
        grid.add(new Label("Name:"),   0, 1); grid.add(nameField,   1, 1);
        grid.add(new Label("Course:"), 0, 2); grid.add(courseField, 1, 2);
        grid.add(new Label("Score:"),  0, 3); grid.add(scoreField,  1, 3);
        grid.add(new Label("Email:"),  0, 4); grid.add(emailField,  1, 4);

        Button addBtn = new Button("Add Student");
        addBtn.setStyle("-fx-background-color: #d83b01; -fx-text-fill: white;");
        addBtn.setPrefWidth(150);

        addBtn.setOnAction(e -> {
            try {
                int id       = Integer.parseInt(idField.getText().trim());
                String name   = nameField.getText().trim();
                String course = courseField.getText().trim();
                int score     = Integer.parseInt(scoreField.getText().trim());
                String email  = emailField.getText().trim();

                String result = stub.addStudent(id, name, course, score, email);
                messageLog.appendText(result + "\n");

                // Clear fields
                idField.clear();
                nameField.clear();
                courseField.clear();
                scoreField.clear();
                emailField.clear();

                // Refresh the list automatically
                loadStudents();

            } catch (NumberFormatException ex) {
                messageLog.appendText("❌ ID and Score must be numbers!\n");
            } catch (Exception ex) {
                messageLog.appendText("❌ Error: " + ex.getMessage() + "\n");
            }
        });

        // Full layout
        VBox root = new VBox(10,
                titleLabel,
                messageLog,
                inputLabel,
                inputField,
                sendBtn,
                studentLabel,
                loadBtn,
                studentList,
                addLabel,
                grid,
                addBtn
        );
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 500, 700));
        stage.setTitle("RMI JavaFX Client - Q4");
        stage.show();

        // Load students on startup
        loadStudents();
    }

    // Helper method to load and refresh student list
    private void loadStudents() {
        try {
            List<String> students = stub.getStudents();
            studentList.getItems().clear();
            studentList.getItems().addAll(students);
        } catch (Exception ex) {
            studentList.getItems().add("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}