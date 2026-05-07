import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) throws RemoteException{
        LocateRegistry.createRegistry(1099);
        DivisionImpl obj = new DivisionImpl();
        try {
            Naming.rebind("rmi://localhost/DivisionService", obj);
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }
}
