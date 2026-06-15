package TDE4;

public class Insert_sort {

    public void swap(int a , int b , int[] velues ){
        int n = velues[a];
        velues[a] = velues[b];
        velues[b] = n;
    }

    public void insert_sort(int[] velues , int size )
    {
        while (size < velues.length) {
            for (int i = size ; i > 0 && velues[i-1] > velues[i] ; i--) {
                swap(i-1, i, velues);
            }
            size++ ;
        }
    }
}
