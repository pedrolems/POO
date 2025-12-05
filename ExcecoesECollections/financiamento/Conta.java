package financiamento;

import java.util.Scanner;

public class Conta {
    public void financiar() throws prestInsuficientes, entInsuficiente{
        Scanner s = new Scanner(System.in);

        System.out.println("Informe o valor total: ");
        double valTotal = s.nextDouble();

        System.out.println("Informe o valor da entrada: ");
        double ent = s.nextDouble();
        if(ent < (valTotal*0.2)) {
            throw new entInsuficiente();
        }

        System.out.println("Informe a quantidade de prestações desejadas: ");
        double prest = s.nextDouble();
        if(prest < 5) {
            throw new prestInsuficientes();
        }

        double parcela = (valTotal - ent) / prest;
        System.out.println("O valor da parcela é " + parcela);
    }
}
