import java.net.MalformedURLException;
import java.rmi.*;

public class Client{
    public static void main(String[] args) {
        try {
            AddInterface obj = (AddInterface)Naming.lookup("rmi://localhost/AddService");
            int result = obj.add(20, 30);
            System.out.println("Result = " +  result);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (NotBoundException e) {
            e.printStackTrace();
        }
    }
}