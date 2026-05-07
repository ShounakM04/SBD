import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FactorialInterface extends Remote {
    public int factorial(int a) throws RemoteException;
}