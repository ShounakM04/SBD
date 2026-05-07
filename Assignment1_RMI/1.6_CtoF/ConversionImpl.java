import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ConversionImpl extends UnicastRemoteObject implements ConversionInterface{
    public ConversionImpl() throws RemoteException{
        super();
    }

    public double convert(double c){
        return 9.0/5.0 * c + 32; 
    }
}
