import java.util.Random;

import mpi.*;

public class AvgMPI {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        
        int n = size*2;
        int chunkSize = n/size;

        int send[] = new int[n];
        int recv[] = new int[chunkSize];
        
        double[] localAvg = new double[1];
        double[] allAvg = new double[size];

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

        int sum = 0;
        for(int i=0; i<recv.length; i++){
            sum += recv[i];
        }

        localAvg[0] = (double)sum/chunkSize;

        MPI.COMM_WORLD.Gather(localAvg, 0, 1, MPI.DOUBLE, allAvg ,0, 1, MPI.DOUBLE, 0);
        if(rank == 0){
            double finalSum = 0;
            for(int i=0; i<size; i++){
                finalSum += allAvg[i];
            }
            double finalAvg = finalSum/size;
            System.out.println("Final Average = " + finalAvg);
        }
        MPI.Finalize();
    }
}