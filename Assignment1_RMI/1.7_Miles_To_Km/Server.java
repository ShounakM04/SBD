import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            DistanceImpl obj = new DistanceImpl();
            Naming.rebind("rmi://localhost/DistanceService", obj);

            System.out.println("Distance Server Ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}