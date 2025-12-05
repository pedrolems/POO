package q1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n1 = 0, n2 = 0;
        double d = 0;

        try{
            System.out.println("Informe o primeiro número");
            n1 = s.nextInt();

            System.out.println("Informe o segundo número");
            n2 = s.nextInt();

            d = n1/n2;
            System.out.println("O resultado da divisão é " + d);

        } catch(ArithmeticException e) {
                System.out.println("Não é possível realizar uma divisão por 0!");
        } catch(InputMismatchException e) {
            System.out.println("Digite um número ou um valor válido para a operação!");
        }


    }
}
