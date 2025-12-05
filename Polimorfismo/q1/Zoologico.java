package q1;

import java.util.Scanner;

public class Zoologico {
    private Animal[] jaulas;
    Scanner s = new Scanner(System.in);

    public Zoologico() {
        jaulas = new Animal[10];
    }

    public void adcAnimais() {
       for(int i = 0 ; i < jaulas.length ; i++) {
           System.out.println("Qual animal você deseja criar? 1 - Cachorro ; 2 - Cavalo ; 3 - Preguiça");
           byte op = s.nextByte();
           s.nextLine();

           if(op == 1) {
               System.out.println("Informe o nome do cachorro");
               String nome = s.nextLine();
               System.out.println("Informe a idade do cachorro");
               int idd = s.nextInt();

               Cachorro c = new Cachorro(nome, idd);

               System.out.println("Nome do cachorro registrado: " + c.nome);
               System.out.println("Idade do cachorro registrado: " + c.idd + "\n");
               c.emitirSom();
               c.correr();

               jaulas[i] = c;

           } else if(op == 2) {
               System.out.println("Informe o nome do cavalo");
               String nome = s.nextLine();
               System.out.println("Informe a idade do cavalo");
               int idd = s.nextInt();

               Cavalo ca = new Cavalo(nome, idd);

               System.out.println("Nome do cavalo registrado: " + ca.nome);
               System.out.println("Idade do cavalo registrado: " + ca.idd + "\n");
               ca.emitirSom();
               ca.correr();

               jaulas[i] = ca;

           } else if(op == 3) {
               System.out.println("Informe o nome da preguiça");
               String nome = s.nextLine();
               System.out.println("Informe a idade da preguiça");
               int idd = s.nextInt();

               Preguica p = new Preguica(nome, idd);

               System.out.println("Nome da preguiça registrado: " + p.nome);
               System.out.println("Idade da preguiça registrado: " + p.idd + "\n");
               p.emitirSom();
               p.subirArvore();

               jaulas[i] = p;
           }
       }
    }

    public void examAnimais() {
        for(int i = 0 ; i < jaulas.length ; i++) {
            Veterinario vet = new Veterinario();
            vet.examinar(jaulas[i]);
        }
    }
}
