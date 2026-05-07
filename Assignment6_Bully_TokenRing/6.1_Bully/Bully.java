import java.util.Scanner;

public class Bully{
    static int n;
    static boolean alive[];

    static void election(int p){
        System.out.println("Starting from: " + p);
        for(int i=p+1; i<n; i++){
            if(alive[i]){
                System.out.println("(" + p + " -> " + i + ")");
                System.out.println(i + " to " + p);
                election(i);
                return;
            }
        }

        System.out.println("Leader is: " + p);
        for(int i=0; i<n; i++){
            if(i != p && alive[i]){
                System.out.println("Message Sent: ");
                System.out.println("(" + p + " -> " + i + ")");
            }
        }
    }

    static void showStatus(){
        System.out.println("Status: ");
        for(int i=0; i<n; i++){
            System.out.println(alive[i] == true ? "UP" : "DOWN");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of processes: ");
        n = sc.nextInt();

        alive = new boolean[n];
        for(int i=0; i<n; i++){
            alive[i] = true;
        }

        System.out.println("Enter choice: ");
        int choice;
        do{
            System.out.println("Menu");
            System.out.println("1. Up a process");
            System.out.println("2. Down a process");
            System.out.println("3. Elect a leader");
            System.out.println("4. Show status");
            System.out.println("5. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter process: ");
                    int proc = sc.nextInt();
                    alive[proc] = true;
                    break;
                case 2:
                    System.out.print("Enter process: ");
                    int proce = sc.nextInt();
                    alive[proce] = false;
                    break;
                case 3:
                    System.out.println("Elect a leader from 0 to " + (n+1));
                    int p = sc.nextInt();
                    if(alive[p]){
                        election(p);
                    }
                    else{
                        System.out.println("Process already down");
                    }
                    break;
                case 4:
                    showStatus();
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
            
                default:
                    break;
            }
        }
        while(choice != 5);
    }
}