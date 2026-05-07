import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            EchoImpl obj = new EchoImpl();
            Naming.rebind("rmi://localhost/EchoService", obj);

            System.out.println("Echo Server Ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}