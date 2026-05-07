import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.registry.LocateRegistry;


public class Server{
    public static void main(String[] args) throws RemoteException {
        try {
            LocateRegistry.createRegistry(1099);
            AddImpl obj = new AddImpl();
            Naming.rebind("rmi://localhost/AddService", obj);
            System.out.println("Server started");
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

    }
}