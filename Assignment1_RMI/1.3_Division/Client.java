import java.net.MalformedURLException;
import java.rmi.*;

public class Client {
    public static void main(String[] args) throws RemoteException{
        try {
            DivisionInterface obj = (DivisionInterface)Naming.lookup("rmi://localhost/DivisionService");
            double result = obj.divide(100, 0);
            System.out.println(result);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (NotBoundException e) {
            e.printStackTrace();
        }

    }
}
