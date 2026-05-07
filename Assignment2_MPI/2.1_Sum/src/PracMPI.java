// import java.util.Random;

// import mpi.*;

// public class PracMPI{
//     public static void main(String[] args) {
//         MPI.Init(args);

//         int rank = MPI.COMM_WORLD.Rank();
//         int size = MPI.COMM_WORLD.Size();

//         int n = size;
//         int chunkSize = n/size;

//         int send[] = new int[n];
//         int recv[] = new int[chunkSize];

//         Random r = new Random();
//         if(rank == 0){
//             send = new int[n];
//             for(int i=0; i<n; i++){
//                 send[i] = r.nextInt(10)*10;
//             }

//             System.out.print("Array Values: ");
//             for(int i=0; i<n; i++){
//                 System.out.print(send[i] + " ");
//             }
//             System.out.println();
//         }

//         MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT, recv, 0, chunkSize, MPI.INT, 0);

//         int localsum = recv[0];

//         System.out.println("Process: " + rank + " Received: " + recv[0] + " localsum: " + localsum);

//         int sendBuf[] = new int[chunkSize];
//         sendBuf[0] = localsum;

//         int gathered[] = new int[n];
//         MPI.COMM_WORLD.Gather(sendBuf, 0, chunkSize, MPI.INT, gathered, 0, chunkSize, MPI.INT, 0); 
//         if(rank == 0){
//             int totalSum = 0;
//             for(int i=0; i<n; i++){
//                 totalSum += gathered[i];
//             }
//             System.out.println("Total final sum: " + totalSum);
//         }
//         MPI.Finalize();
//     }
// }

import java.util.Random;

import mpi.*;

public class PracMPI {
    public static void main(String args[]) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = size;
        int chunkSize = 1;   // each process gets 1 element

        int[] send = new int[n];
        int[] recv = new int[chunkSize];

        // Root initializes array
        Random r = new Random();
        if (rank == 0) {
            for (int i = 0; i < n; i++) {
                send[i] = r.nextInt(10) ;   // [1,2,3,4]
                System.out.print(send[i] + " ");
            }
        }
        System.out.println();

        // Scatter: distribute one element to each process
        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT,
                               recv, 0, chunkSize, MPI.INT, 0);

        int localValue = recv[0];
        int prefixSum = localValue;

        // 🔥 CORE LOGIC: cumulative sum using send/receive
        if (rank != 0) {
            int[] temp = new int[1];

            // receive sum from previous process
            MPI.COMM_WORLD.Recv(temp, 0, 1, MPI.INT, rank - 1, 0);

            prefixSum = temp[0] + localValue;
        }

        // send updated sum to next process
        if (rank != size - 1) {
            int[] temp = new int[]{prefixSum};
            MPI.COMM_WORLD.Send(temp, 0, 1, MPI.INT, rank + 1, 0);
        }

        // print result
        System.out.println("Process " + rank + " Intermediate Sum: " + prefixSum);

        MPI.Finalize();
    }
}
//PS C:\Users\hp\OneDrive\Desktop\DS_Practical\DS\Assignment2_MPI\2.1_Sum> javac -cp ".;lib/mpj.jar" src/PracMPI.java   
//PS C:\Users\hp\OneDrive\Desktop\DS_Practical\DS\Assignment2_MPI\2.1_Sum> mpjrun.bat -np 4 -cp ".;lib/mpj.jar;src" PracMPI