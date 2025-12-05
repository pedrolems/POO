package algfunds;

import java.util.Scanner;

public class AlgFund4 {
    public void fat() {
        Scanner ent = new Scanner(System.in);
        System.out.println("Informe o número para o fatorial");
        int num = ent.nextInt();

        long fat = 1;

        for(int i = 1 ; i <= num ; i++) {
            fat = fat*i;
        }

        System.out.println("Fatorial do número informado é: " + fat);
    }
}
