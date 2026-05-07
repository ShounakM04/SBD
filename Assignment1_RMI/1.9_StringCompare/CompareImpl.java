import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CompareImpl extends UnicastRemoteObject implements CompareInterface {

    protected CompareImpl() throws RemoteException {
        super();
    }

    
    public String compareString(String a, String b){
        if(a.compareTo(b) > 0){
            return a;
        }
        return b;
    }
}