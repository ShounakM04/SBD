package countVowels;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Impl extends UnicastRemoteObject implements CountInterface{
    public Impl() throws RemoteException{
        super();
    }

    public int countVowels(String str){
        int size = str.length();
        int count = 0;
        for(int i=0; i<size; i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count;
    }
    
}
