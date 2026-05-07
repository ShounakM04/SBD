import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import UpperApp.*;
import org.omg.CORBA.*;


public class Client {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            Upper obj = UpperHelper.narrow(ncRef.resolve_str("UpperService"));
            String a = "abc";
            String b = obj.toUpper(a);
            System.out.println(a + " " + b);
        }
        catch (Exception e) {

        }
    }

    
}
