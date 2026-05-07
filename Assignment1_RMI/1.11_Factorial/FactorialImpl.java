import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class FactorialImpl extends UnicastRemoteObject implements FactorialInterface {

    protected FactorialImpl() throws RemoteException {
        super();
    }

    public int factorial(int a) throws RemoteException{
        if (a <= 1) return 1;
        return a * factorial(a - 1);
    }
}