package q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Animal []a = new Animal[2];
        Scanner s = new Scanner(System.in);

        for(int i = 0 ; i < a.length ; i++) {
            System.out.println("Qual animal deseja criar? c - Cachorro ou p - Preguiça?");
            String op = s.nextLine();

            if(op.equals("c")) {
                System.out.println("Informe o nome do cachorro:");
                String nome = s.nextLine();

                System.out.println("Informe a idade do cachorro:");
                int idd = s.nextInt();
                s.nextLine();

                System.out.println("O cachorro corre?");
                boolean corre = s.nextBoolean();
                s.nextLine();

                Animal a1 = new Cachorro(nome,idd,corre);
                a1.emitirSom();
                if(a1 instanceof Cachorro cachorro) {
                    cachorro.correr();
                }

                a[i] = a1;

            } else if(op.equals("p")) {
                System.out.println("Informe o nome da preguiça:");
                String nome = s.nextLine();

                System.out.println("Informe a idade da preguiça:");
                int idd = s.nextInt();
                s.nextLine();

                System.out.println("A preguiça escala?");
                boolean corre = s.nextBoolean();
                s.nextLine();

                Animal a2 = new Preguica(nome,idd,corre);
                a2.emitirSom();
                if(a2 instanceof Preguica preguica) {
                    preguica.escalar();
                }

                a[i] = a2;

            }
        }
    }
}
