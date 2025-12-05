package financiamento;

import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Você deseja fazer um financiamento? s - sim ; n - não");
        String op = s.nextLine();
        if(op.equals("s")) {
            try{
                Conta c = new Conta();
                c.financiar();
            } catch(entInsuficiente e) {
                System.out.println(e.getMessage());
            } catch(prestInsuficientes e) {
                System.out.println(e.getMessage());
            }
        } else if(op.equals("n")){
            System.out.println("Vai tomar no cu");
        }
    }
}
