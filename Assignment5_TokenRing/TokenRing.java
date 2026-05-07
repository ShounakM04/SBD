import java.util.*;

public class TokenRing{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Nodes: ");
        int n = sc.nextInt();
        System.out.println("Tokens: ");
        for(int i=0; i<n; i++){
            System.out.print(i + " -> ");
        }
        System.out.println("0");

        int choice;
        int token = 0;
        do{
            System.out.println("Enter Sender: ");
            int sender = sc.nextInt();
            System.out.println("Enter Receiver: ");
            int receiver = sc.nextInt();
            // sc.next();
            System.out.println("Enter Data: ");
            String data = sc.next();

            // System.out.println("Current token position: " + token);
            while(token != sender){
                System.out.print(token + " -> ");
                token = (token+1)%n;
            }
            System.out.println(sender);

            System.out.println("Process " + sender + "Now entering critical section.");
            System.out.println(sender + " Sending data " + data);

            int i = sender;
            while(i != receiver){
                System.out.println("Data forwarded by " + i + " to " + (i+1)%n);
                i = (i+1)%n;
            }
            System.out.println("Press 1 if you want to continue else 0 to stop");
            choice = sc.nextInt();
        }
        while(choice == 1);
        sc.close();
    }
}