import java.rmi.*;

public interface MultiplyInterface extends Remote{
    int multiply(int a, int b) throws RemoteException;
}