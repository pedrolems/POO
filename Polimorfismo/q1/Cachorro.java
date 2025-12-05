package q1;

public class Cachorro extends Animal {
    public Cachorro(String nome, int idd) {
        super(nome, idd);
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    public void correr() {
        System.out.println("O cachorro correu!");
    }

}
