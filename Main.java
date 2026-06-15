package TDE4;

public class Main {

    static final String PASTA = "TDE4/";

    static int[] copiar(int[] origem)
    {
        int[] nova = new int[origem.length];
        for(int i = 0 ; i < origem.length ; i++)
        {
            nova[i] = origem[i];
        }
        return nova ;
    }

    public static void main(String[] args)
    {
        String[] arquivos = {
            "aleatorio_100.csv",   "aleatorio_1000.csv",   "aleatorio_10000.csv",
            "crescente_100.csv",   "crescente_1000.csv",   "crescente_10000.csv",
            "decrescente_100.csv", "decrescente_1000.csv", "decrescente_10000.csv"
        };

        System.out.printf("%-22s %14s %14s %14s%n", "Arquivo", "Bubble (ms)", "Insertion (ms)", "Quick (ms)");
        System.out.println("-------------------------------------------------------------------------");

        for(int a = 0 ; a < arquivos.length ; a++)
        {
            LeitorCSV leitor = new LeitorCSV();
            int[] dados = leitor.ler(PASTA + arquivos[a]);

            int[] c1 = copiar(dados);
            long inicioBubble = System.nanoTime();
            new buble_sort().bubble_Sort(c1, c1.length);
            long fimBubble = System.nanoTime();
            double tBubble = (fimBubble - inicioBubble) / 1000000.0 ;

            int[] c2 = copiar(dados);
            long inicioInsert = System.nanoTime();
            new Insert_sort().insert_sort(c2, 0);
            long fimInsert = System.nanoTime();
            double tInsert = (fimInsert - inicioInsert) / 1000000.0 ;

            int[] c3 = copiar(dados);
            long inicioQuick = System.nanoTime();
            new Quick_sort().quick_sort(c3, 0, c3.length - 1);
            long fimQuick = System.nanoTime();
            double tQuick = (fimQuick - inicioQuick) / 1000000.0 ;

            System.out.printf("%-22s %14.3f %14.3f %14.3f%n", arquivos[a], tBubble, tInsert, tQuick);
        }
    }
}
