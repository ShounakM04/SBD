import java.util.Random;

import mpi.*;

public class AvgMPI{
    public static void main(String[] args) {
        MPI.Init(args);

        int size = MPI.COMM_WORLD.Size();
        int rank = MPI.COMM_WORLD.Rank();

        int n = size*2;
        int chunksize = n/size;

        int send[] = new int[n];
        int recv[] = new int[chunksize];

        Random r = new Random();

        if(rank == 0){
            send = new int[n];
            for(int i=0; i<n; i++){
                send[i] = r.nextInt(10);
            }
            System.out.println("Array: ");
            for(int i=0; i<n; i++){
                System.out.print(send[i] + " ");
            }
            System.out.println();
        }

        MPI.COMM_WORLD.Scatter(send, 0, chunksize, MPI.INT, recv, 0, chunksize, MPI.INT, 0);

        double localavg[] = new double[1];
        double totalavg[] = new double[n];
        int sum = 0;
        for(int i=0; i<recv.length; i++){
            sum += recv[i];
        }
        localavg[0] = (double)sum/chunksize;
        MPI.COMM_WORLD.Gather(localavg, 0, 1, MPI.DOUBLE, totalavg, 0, 1, MPI.DOUBLE, 0);

        if(rank == 0){
            double finalSum = 0;
            for(int i=0; i<size; i++){
                finalSum += totalavg[i];
            }
            double finalAvg = finalSum/size;
            System.out.println(finalAvg);
        }

        MPI.Finalize();
    }
}

// 1 2    3 4    5 6    7 8