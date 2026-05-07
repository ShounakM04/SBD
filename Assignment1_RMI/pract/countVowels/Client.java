package countVowels;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class Client {
    public static void main(String[] args) throws MalformedURLException, RemoteException, NotBoundException {
        CountInterface obj = (CountInterface)Naming.lookup("vowelService");
        int result = obj.countVowels("aeioujegeg");
        System.out.println("Result: " + result);
    }
}
