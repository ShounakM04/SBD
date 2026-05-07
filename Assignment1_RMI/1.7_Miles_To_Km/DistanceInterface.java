import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DistanceInterface extends Remote {
    double milesToKm(double miles) throws RemoteException;
}