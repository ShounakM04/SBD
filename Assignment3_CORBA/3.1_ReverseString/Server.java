import ReverseApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;


public class Server{
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            ReverseImpl obj = new ReverseImpl();
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(obj);
            Reverse href = ReverseHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            NameComponent path[] = ncRef.to_name("ReverseService");
            ncRef.rebind(path, href);
            System.out.println("Server Started");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}