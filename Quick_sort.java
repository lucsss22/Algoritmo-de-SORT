package TDE4;

public class Quick_sort {

    public void swap(int a , int b , int[] velues ){
        int n = velues[a];
        velues[a] = velues[b];
        velues[b] = n;
    }

    public void quick_sort(int[] velues , int inicio , int fim )
    {
        if(inicio < fim)
        {
            int p = particiona(velues, inicio, fim);
            quick_sort(velues, inicio, p - 1);   
            quick_sort(velues, p + 1, fim);     
        }
    }

    private int particiona(int[] velues , int inicio , int fim )
    {
        int meio = (inicio + fim) / 2 ;
        swap(meio, fim, velues);         
        int pivot = velues[fim];
        int index_pivot = inicio - 1 ;

        for(int j = inicio ; j < fim ; j++)
        {
            if(velues[j] <= pivot)
            {
                index_pivot++ ;
                swap(index_pivot, j, velues);
            }
        }
        swap(index_pivot + 1, fim, velues);
        return index_pivot + 1 ;
    }
}
