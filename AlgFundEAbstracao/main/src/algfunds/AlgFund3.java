package algfunds;

import java.util.Scanner;

public class AlgFund3 {
    public void soma() {
        Scanner ent = new Scanner(System.in);
        System.out.println("Informe a quantidade de números a serem somados");
        int tam = ent.nextInt();

        double soma = 0;
        int num;
        int i = 0;

        while(i < tam) {
            i++;
            System.out.println("Informe o número " + i);
            num = ent.nextInt();
            soma = soma + num;
        }

        System.out.println("Resultado da soma: " + soma);
    }
}
