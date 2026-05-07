import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) throws RemoteException {
        LocateRegistry.createRegistry(1099);
        MultImpl obj = new MultImpl();
        try {
            Naming.rebind("rmi://localhost/MultiplyService", obj);
            System.out.println("Server Started");
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }
}
