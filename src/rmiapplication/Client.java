package rmiapplication;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class Client extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        StudentService service = (StudentService) registry.lookup("StudentService");

        List<Student> students = service.getAllStudents();

        ObservableList<Student> observableList = FXCollections.observableArrayList(students);
        ListView<Student> listView = new ListView<>(observableList);

        BorderPane root = new BorderPane();
        root.setCenter(listView);

        Scene scene = new Scene(root, 500, 300);
        stage.setScene(scene);
        stage.setTitle("Student Records (via RMI)");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}