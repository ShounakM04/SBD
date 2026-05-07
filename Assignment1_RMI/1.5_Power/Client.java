import java.rmi.*;

public class Client {
    public static void main(String[] args) {
        try {
            PowerInterface obj = (PowerInterface)
                Naming.lookup("rmi://localhost/PowerService");

            int n = 5;
            int result = obj.powerOfTwo(n);

            System.out.println("2^" + n + " = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
