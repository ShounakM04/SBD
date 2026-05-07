package countVowels;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CountInterface extends Remote{
    public int countVowels(String str) throws RemoteException;
}
