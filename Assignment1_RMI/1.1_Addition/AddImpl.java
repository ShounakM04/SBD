import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class AddImpl extends UnicastRemoteObject implements AddInterface{
    public AddImpl() throws RemoteException{
        super();
    }

    public int add(int a, int b){
        System.out.println(a + " + " + b);
        return a+b;
    }
}