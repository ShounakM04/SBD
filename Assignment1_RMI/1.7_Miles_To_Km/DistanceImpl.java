import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class DistanceImpl extends UnicastRemoteObject implements DistanceInterface {

    protected DistanceImpl() throws RemoteException {
        super();
    }

    public double milesToKm(double miles) throws RemoteException {
        return miles * 1.60934;
    }
}