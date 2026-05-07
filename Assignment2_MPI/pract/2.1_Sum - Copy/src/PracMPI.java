import java.util.Random;

import mpi.*;

public class PracMPI{
    public static void main(String[] args) {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = size;
        int chunkSize = n/size;

        int send[] = new int[n];
        int recv[] = new int[chunkSize];

        Random r = new Random();

        if(rank == 0){
            send = new int[n];
            for(int i=0; i<n; i++){
                send[i] = r.nextInt(10) + 1;
            }
            System.out.print("Array: ");
            for(int i=0; i<n; i++){
                System.out.print(send[i] + " ");
            }
            System.out.println();
        }

        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT, recv, 0, chunkSize, MPI.INT, 0);

        int localProd = recv[0];
        System.out.println("Process: " + rank + " Received: " + recv[0] + "Local Product: " + localProd);

        int sendBuf[]= new int[chunkSize];
        sendBuf[0] = localProd;

        int gathered[] = new int[n];
        MPI.COMM_WORLD.Gather(sendBuf, 0, chunkSize, MPI.INT, gathered, 0, chunkSize, MPI.INT, 0);
        if(rank == 0){
            int globalProd = 1;
            for(int i=0; i<n; i++){
                globalProd *= gathered[i];
            }
            System.out.println("Final Product: " + globalProd);
        }
        MPI.Finalize();
    }
}