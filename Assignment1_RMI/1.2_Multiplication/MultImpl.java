import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class MultImpl extends UnicastRemoteObject implements MultiplyInterface{
    public MultImpl() throws RemoteException{
        super();
    }
    public int multiply(int a, int b){
        return a*b;
    }
}
