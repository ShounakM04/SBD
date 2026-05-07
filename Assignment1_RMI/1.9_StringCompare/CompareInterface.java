import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CompareInterface extends Remote {
    public String compareString(String a, String b) throws RemoteException;
}