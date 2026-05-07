import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class Client {
    public static void main(String[] args) {
        try {
            ConversionInterface obj = (ConversionInterface)Naming.lookup("rmi://localhost/convertService");
            double c = 40.0;
            double f = obj.convert(c);
            System.out.println("Degree celsius: " + c);
            System.out.println("Degree Fahrenheit: " + f);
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
