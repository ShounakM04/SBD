import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            PowerImpl obj = new PowerImpl();
            Naming.rebind("rmi://localhost/PowerService", obj);

            System.out.println("Power Server Ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
