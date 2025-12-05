package lerArquivos;

import java.io.BufferedReader;
import java.io.FileReader;

public class testeLeitura {
    public static void main(String[] args) throws Exception {
        String caminhoArq = "C:/Users/pedro/OneDrive/Documentos/teste.txt/"; //caminho absoluto de arquivo
        try(BufferedReader leitor = new BufferedReader(new FileReader(caminhoArq))) {

            String linha = leitor.readLine();
            do {
                System.out.println(linha);
                linha = leitor.readLine();
            } while(linha != null);

    } catch(Exception e) {
            System.out.println("Erro! Tente novamente");
        }
    }
     }
