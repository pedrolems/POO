public class Princ {
    public static void main(String[] args) {
        ContaCorrente c1 = new ContaCorrente("12345", 1321f, "Pedro", 2000f);
        ContaPoupana c2 = new ContaPoupana("67890", 2500f, "Jorge", 2);

        c1.mostra();
        c2.mostra();
    }


}
