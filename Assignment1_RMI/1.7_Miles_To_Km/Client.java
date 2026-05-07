import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            DistanceInterface obj = (DistanceInterface)
                Naming.lookup("rmi://localhost/DistanceService");

            double miles = 10;
            double km = obj.milesToKm(miles);

            System.out.println("Miles: " + miles);
            System.out.println("Kilometers: " + km);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}