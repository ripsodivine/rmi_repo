package rmiapplication;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            StudentServiceImpl service = new StudentServiceImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("StudentService", service);

            System.out.println("Server ready. Waiting for client requests...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}