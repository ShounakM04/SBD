import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            CountInterface obj = (CountInterface)
                Naming.lookup("rmi://localhost/CountService");

            String a = "Shounak";
            int response = obj.countVowels(a);

            System.out.println("Server Response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}