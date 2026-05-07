import mpi.*;

public class MPIProduct{
    public static void main(String[] args) {
        MPI.Init(args);
        
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = size;
        int chunkSize = n/size;

        int []send = null;
        int []recv = new int[chunkSize];

        if(rank == 0){
            send = new int[n];
            for(int i=0; i<n; i++){
                send[i] = i+1; 
            }
        }
        else{
            send = new int[n];
        }

        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT, recv, 0, chunkSize, MPI.INT, 0);

        int prod = 1;
        for(int i=0; i<recv.length; i++){
            prod = prod*recv[i];
        }

       System.out.println("Process " + rank + " Product: " + prod);
       MPI.Finalize();

    }
}