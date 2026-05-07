import java.rmi.*;
public interface ConversionInterface extends Remote{
    public double convert(double c) throws RemoteException;
}
