package TDE4;

public class buble_sort{

    public void swap(int a , int b , int[] velues ){
        int n = velues[a];
        velues[a] = velues[b];
        velues[b] = n;
    }

    public void bubble_Sort(int[] velues , int tamanho)
    {
        if(tamanho <= 1)
        {
            return ; 
        }

        for(int z = 0 ; z < tamanho - 1 ; z++)
        {
            if(velues[z] > velues[z+1])
            {
                swap(z, z+1, velues);
            }
        }

        
        bubble_Sort(velues, tamanho - 1);
    }
}
