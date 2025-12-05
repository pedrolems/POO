package algfunds;

import java.util.Scanner;

public class AlgFund5 {
    public long fatorial(long num) {
        long fat = 1;

        for (int i = 1 ; i <= num ; i++) {
            fat = i*fat;
        }

        return fat;
    }

    public void seqInfinity() {
        System.out.println("Informe o número de termos");
        Scanner ent = new Scanner(System.in);
        int tam = ent.nextInt();
        System.out.println("Informe o valor de x ");
        float x = ent.nextFloat();

        double term;
        double soma = 0;
        int i = -1;
        int sinal = -1;

        for(int j = 1 ; j <= tam ; j++) {
            i = i + 2;
            sinal = -sinal;
            term = sinal*Math.pow(x, i)/fatorial(i);
            soma = soma + term;
        }

        System.out.println("Valor da soma = " + soma);


    }
}
