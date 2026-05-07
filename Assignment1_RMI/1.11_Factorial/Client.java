import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            FactorialInterface obj = (FactorialInterface)
                Naming.lookup("rmi://localhost/FactorialService");

            int a = 5;
            int response = obj.factorial(a);

            System.out.println("Server Response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}