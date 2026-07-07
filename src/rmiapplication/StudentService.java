package rmiapplication;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface StudentService extends Remote {
    // Declares the method the client will call remotely
    List<Student> getAllStudents() throws RemoteException;
}