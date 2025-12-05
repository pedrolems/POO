package q5;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Escrita {
    public static void main(String[] args) throws Exception{
        Scanner s = new Scanner(System.in);
        ArrayList<Eleitor> eleitores = new ArrayList<>();

        String cpf;
        int anoNasc;
        byte voto;

        do {
            try {
                System.out.println("Informe o cpf do eleitor: ");
                cpf = s.nextLine();

                System.out.println("Informe o ano de nascimento do eleitor: ");
                anoNasc = s.nextInt();

                System.out.println("Informe o voto do eleitor: ");
                voto = s.nextByte();
                s.nextLine();

                Eleitor e = new Eleitor(cpf, anoNasc, voto);
                System.out.println(e.toString());
                eleitores.add(e);

            } catch (InputMismatchException e) {
                throw new InputMismatchException("Informe um texto ou valor esperado!");
            } catch (Exception e) {
                throw new Exception("Erro ocorreu!");
            }
        } while(voto == 1 || voto == 2 || voto == 3);
    }
}
