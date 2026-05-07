import java.util.Random;

import mpi.*;

public class Reciprocal{
    public static void main(String[] args) {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = size;
        int chunkSize = n/size;

        int[] send = new int[n];
        int[] recv = new int[chunkSize];

        if(rank == 0){
            send = new int[n];
            Random rand = new Random();
            for(int i=0; i<n; i++){
                send[i] = rand.nextInt(10);
                System.out.print(send[i] + " ");
            }
            System.out.println();
        }

        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT, recv, 0, chunkSize, MPI.INT, 0);

        double[] rec = new double[chunkSize];
        for(int i=0; i<recv.length; i++){
            rec[i] = 1.0/recv[i];
        }


        double[] res = new double[n];
        MPI.COMM_WORLD.Gather(rec, 0, chunkSize, MPI.DOUBLE, res, 0, chunkSize, MPI.DOUBLE, 0);
        if(rank == 0){
            System.out.print("Reciprocal Array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(res[i] + " ");
            }
            System.out.println();
        }
        MPI.Finalize();
    }
}