// Name: Mukunzi Justin Ryan | Student Number: 220270 | Date: 24/05/2026
package rmiapplication;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface HelloInterface extends Remote {
    String sayHello() throws RemoteException;
    String echoMessage(String text) throws RemoteException;
    List<String> getStudents() throws RemoteException;
    String addStudent(int id, String name, String course, int score, String email) throws RemoteException;
}