import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Master{
    public static void main(String[] args) throws Exception{
        ServerSocket ss = new ServerSocket(9999);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of clients: ");
        int n = sc.nextInt();

        BufferedReader in[] = new BufferedReader[n];
        Socket s[] = new Socket[n];
        PrintWriter out[] = new PrintWriter[n];

        for(int i=0; i<n; i++){
            s[i] = ss.accept();
            in[i] = new BufferedReader(new InputStreamReader(s[i].getInputStream()));
            out[i] = new PrintWriter(s[i].getOutputStream(), true);
        }

        while(true){
            double t[] = new double[n];
            double sum = 0;
            for(int i=0; i<n; i++){
                t[i] = Double.parseDouble(in[i].readLine());
                sum += t[i];
            }

            double serverTime = System.currentTimeMillis()/1000;
            sum += serverTime;

            double avg = sum/(n+1);

            System.out.println("Average: " + avg);

            for(int i=0; i<n; i++){
                out[i].println(avg - t[i]);
            }
        }
    }
}