import java.rmi.*;
public interface PowerInterface extends Remote {
    int powerOfTwo(int n) throws RemoteException;
}
