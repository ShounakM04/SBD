import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            FactorialImpl obj = new FactorialImpl();
            Naming.rebind("rmi://localhost/FactorialService", obj);

            System.out.println("Server Ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}