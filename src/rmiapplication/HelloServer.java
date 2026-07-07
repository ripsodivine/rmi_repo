// HelloServer.java
// Name: [Person B Name] | Student Number: [No] | Date: 24/05/2026
package rmiapplication;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class HelloServer extends UnicastRemoteObject implements HelloInterface {

    protected HelloServer() throws RemoteException {
        super();
    }

    @Override
    public String sayHello() throws RemoteException {
        return "Mukunzi Justin Ryan, how are you doing today?";
    }

    @Override
    public String echoMessage(String text) throws RemoteException {
        return "You entered: " + text;
    }

    @Override
    public List<String> getStudents() throws RemoteException {
        List<String> students = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rmi_db", "root", "Harshvir082005");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student_data");
            while (rs.next()) {
                students.add(
                    rs.getInt("ID") + " | " +
                    rs.getString("NAME") + " | " +
                    rs.getString("COURSE") + " | " +
                    rs.getInt("SCORE") + " | " +
                    rs.getString("EMAIL")
                );
            }
            conn.close();
        } catch (Exception e) {
            students.add("DB Error: " + e.getMessage());
        }
        return students;
    }

    @Override
    public String addStudent(int id, String name, String course, int score, String email) throws RemoteException {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rmi_db", "root", "Harshvir082005");
            String sql = "INSERT INTO student_data VALUES (" + id + ", '" + name + "', '" + course + "', " + score + ", '" + email + "')";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            conn.close();
            return "Student " + name + " added successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public static void main(String[] args) throws RemoteException {
        try {
            HelloServer obj = new HelloServer();
            Registry registry = LocateRegistry.getRegistry("10.52.17.45", 1099);
            registry.rebind("HelloService", obj);
            System.out.println("Server is ready and waiting...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}