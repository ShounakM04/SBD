import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class DivisionImpl extends UnicastRemoteObject implements PowerInterface{
    public DivisionImpl() throws RemoteException {
        super();
    }
    public double divide(double a, double b) throws ArithmeticException {
        if(b == 0) throw new ArithmeticException("Divide by zero not allowed");
        return a/b;
    }
}
