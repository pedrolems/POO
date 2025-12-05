package q2;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Vetor {
    public void preencherVetor() {
        Scanner s = new Scanner(System.in);
        int []vetor = new int[10];
        int val;
        int i = 0;

        try {
            do {
                System.out.println("Informe um valor para o vetor (Digite 0 para parar): ");
                val = s.nextInt();
                vetor[i] = val;
                i++;
            } while(val != 0);

        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Vetor só pode armazenar 10 valores!");

        } catch(InputMismatchException e) {
            System.out.println("Digite um número ou um valor válido para preencher o vetor!");
        }
        System.out.println(Arrays.toString(vetor));
    }
}
