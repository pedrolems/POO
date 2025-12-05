package exercicio6;

public class Princ {
    public static void main(String[] args) {
        Conta c = new Conta();

        c.cpf = "12345678900";
        c.numbanco = 1234;
        c.saldo = 10000f;

        c.verifCliente();
        c.bonifConta();
        c.saqConta();
        c.depConta();

        System.out.println(c);


    }
}
