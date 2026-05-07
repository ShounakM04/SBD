import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class Client {
    public static void main(String[] args) throws RemoteException, MalformedURLException, NotBoundException {
        AddInterface obj = (AddInterface)Naming.lookup("rmi://localhost/AddService");
        int result = obj.add(10, 20);
        System.out.println(result);
    }
    
}