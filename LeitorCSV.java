package TDE4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorCSV {

    ArrayListEu<Integer> dados = new ArrayListEu<Integer>();

    public int[] ler(String caminho)
    {
        try (FileReader fr = new FileReader(caminho);
             BufferedReader br = new BufferedReader(fr)) {

            String linha = br.readLine();   

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if(linha.length() > 0)
                {
                    this.dados.ADD(Integer.parseInt(linha));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        int[] velues = new int[this.dados.size()];
        for(int i = 0 ; i < this.dados.size() ; i++)
        {
            velues[i] = this.dados.get(i);
        }
        return velues ;
    }
}
