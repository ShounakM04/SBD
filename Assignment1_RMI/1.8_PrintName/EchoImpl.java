import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class EchoImpl extends UnicastRemoteObject implements EchoInterface {

    protected EchoImpl() throws RemoteException {
        super();
    }

    public String sayHello(String name) throws RemoteException {
        return "Hello " + name;
    }
}