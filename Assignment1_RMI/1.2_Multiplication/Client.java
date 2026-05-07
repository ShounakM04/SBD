import java.net.MalformedURLException;
import java.rmi.*;


public class Client {
    public static void main(String[] args) throws RemoteException{
        try {
            System.out.println("Y9");
            MultiplyInterface obj = (MultiplyInterface)Naming.lookup("rmi://localhost/MultiplyService");
            int result = obj.multiply(10, 20);
            System.out.println("Result = " + result);
        } catch (MalformedURLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (RemoteException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (NotBoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
