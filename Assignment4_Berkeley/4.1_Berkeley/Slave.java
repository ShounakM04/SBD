import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.Buffer;
import java.util.Random;
import java.util.Scanner;

public class Slave{
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter server ip: ");
        String host = sc.next();
        
        Socket s = new Socket(host, 9999);

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Random r = new Random();
        while(true){
            double local = System.currentTimeMillis()/1000 + (r.nextDouble()*10 - 5);
            out.println(local);
            double diff = Double.parseDouble(in.readLine());
            double total = local + diff;

            System.out.println("Local: " + local);
            System.out.println("Total: " + total);

            Thread.sleep(5000);
        }

    }
}