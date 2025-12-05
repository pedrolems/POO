package exerciciodaora;

public class Princ {
    public static void main(String[] args) {
        Empregado e1 = new Empregado("Pedro", "Lemos" , 1234.9f);
        e1.fornAument();
        System.out.println("Salário anual do funcionário " + e1.getNome() + " é " + e1.getSal()*12);
        Empregado e2 = new Empregado("Carlos" , "Jhonatan" , 2775.76f);
        e2.fornAument();
        System.out.println("Salário anual do funcionário " + e2.getNome() + " é " + e2.getSal()*12);


    }
}
