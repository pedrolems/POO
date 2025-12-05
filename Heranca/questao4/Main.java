public class Main {
    public static void main(String[] args) {
        Carro c = new Carro("Ford" , "Mustang", (short)2028 , (byte)4);
        Moto m = new Moto("Honda", "Bros", (short) 2024, (byte)6);

        c.mostra();
        m.mostra();
    }
}
