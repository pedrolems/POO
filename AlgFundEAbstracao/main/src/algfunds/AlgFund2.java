package algfunds;

import java.util.Scanner;

public class AlgFund2 {
    public void cont() {
        Scanner ent = new Scanner(System.in);
        System.out.println("Informe a quantidade de alunos");
        int tam = ent.nextInt();

        int nota;
        int cont = 0;
        int i = 0;

        int apv = 0;
        int rpv = 0;

        while(i < tam) {
            i++;
            System.out.println("Informe a nota do aluno " + i);
            nota = ent.nextInt();

            if(nota >= 7) {
                apv++;
            } else {
                rpv++;
            }
        }

        System.out.println("Tamanho da turma: " + tam);
        System.out.println("Aprovados: " + apv + " ; Reprovados: " + rpv);
    }
}
