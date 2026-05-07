import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            CompareInterface obj = (CompareInterface)
                Naming.lookup("rmi://localhost/CompareService");

            String a = "Shounak";
            String b = "abc";
            String response = obj.compareString(a, b);

            System.out.println("Server Response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}