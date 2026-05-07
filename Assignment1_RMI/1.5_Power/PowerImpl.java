import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class PowerImpl extends UnicastRemoteObject implements PowerInterface{
    public PowerImpl() throws RemoteException {
        super();
    }
    public int powerOfTwo(int n) throws RemoteException {
        return (int)Math.pow(2, n);
    }
}
