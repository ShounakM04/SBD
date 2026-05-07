import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            EchoInterface obj = (EchoInterface)
                Naming.lookup("rmi://localhost/EchoService");

            String name = "Shounak";
            String response = obj.sayHello(name);

            System.out.println("Server Response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}