import java.rmi.*;
public interface DivisionInterface extends Remote {
    public double divide(double a, double b) throws RemoteException;
}
