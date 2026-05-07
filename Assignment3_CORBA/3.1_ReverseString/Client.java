import ReverseApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;

public class Client{
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            Reverse obj = ReverseHelper.narrow(ncRef.resolve_str("ReverseService"));

            String input = "Shounak";
            String output = obj.reverseString(input);

            System.out.println(input + " " + output);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}