package exerciciobacana3;

public class Princ {
    public static void main(String[] args) {
        Elevador e1 = new Elevador((short) 0 , (short) 10, (byte) 8, (byte) 0);
        e1.setCap((byte)8);
        e1.setPresen((byte) 3);
        e1.setAndatual((byte) 10);

        e1.sobAndar();

        System.out.println("O andar atual da primeira pessoa é " + e1.getAndatual() + " e tem " + e1.getPresen() + " pessoas no elevador");

    }
}
