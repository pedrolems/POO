package questao3;

public class Main {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor("Jorge", "Rua Osvaldo Neto", "859123456", 1000, 600);
        System.out.println(f1);
        f1.calcSaldo();

        System.out.println("\n");

        Administrador a1 = new Administrador("Clovis", "Rua D", "859345678", 12345, 2500.0, 15, 312.3);
        System.out.println(a1);
        a1.calcSal();

        System.out.println("\n");

        Operario o1 = new Operario("José", "Rua E", "85987643", 10203, 2000.0, 8, 500.3, 10);
        System.out.println(o1);
        o1.calcSal();

        System.out.println("\n");

        Vendedor v1 = new Vendedor("Joílton" , "Rua D", "85997554311", 20654, 2300.0, 10, 1600, 10);
        System.out.println(v1);
        v1.calcSal();
    }
}
