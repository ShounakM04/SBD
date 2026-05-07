import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CountImpl extends UnicastRemoteObject implements CountInterface {

    protected CountImpl() throws RemoteException {
        super();
    }

    public int countVowels(String a) throws RemoteException{
        int n = a.length();
        int count = 0;
        for(int i=0; i<n; i++){
            char ch = a.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count;
    }
}