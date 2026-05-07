import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) throws MalformedURLException {
        try {
            LocateRegistry.createRegistry(1099);
            ConversionImpl obj = new ConversionImpl();
            Naming.rebind("rmi://localhost/convertService", obj);
        } catch (RemoteException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
    }
}
