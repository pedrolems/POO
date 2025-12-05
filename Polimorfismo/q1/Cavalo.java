package q1;

public class Cavalo extends Animal{
    public Cavalo(String nome, int idd) {
        super(nome, idd);
    }

    @Override
    public void emitirSom() {
        System.out.println("Rrrrri");
    }

    public void correr() {
        System.out.println("O cavalo correu!");
    }

}
