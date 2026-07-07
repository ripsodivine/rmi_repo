// Name: Mukunzi Justin Ryan | Student Number: 220270 | Date: 24/05/2026
package rmiapplication;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class HelloClient {

    public static void main(String[] args) throws Exception {
        // Connect to Person A's registry
        Registry registry = LocateRegistry.getRegistry("10.52.17.45", 1099);
        HelloInterface stub = (HelloInterface) registry.lookup("HelloService");
        String result = stub.sayHello();
        System.out.println("Server says: " + result);
    }

}