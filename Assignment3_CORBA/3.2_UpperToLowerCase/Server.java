import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.*;
import UpperApp.*;
import org.omg.CORBA.*;
public class Server{
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            UpperImpl obj = new UpperImpl();
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(obj);
            Upper href = UpperHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            NameComponent path[] = ncRef.to_name("UpperService");
            ncRef.rebind(path, href);

            System.out.println("Server started");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}