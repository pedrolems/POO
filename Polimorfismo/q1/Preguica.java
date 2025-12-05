package q1;

public class Preguica extends Animal{
    public Preguica(String nome, int idd) {
        super(nome, idd);
    }

    @Override
    public void emitirSom() {
        System.out.println("aíííííí");
    }

    public void subirArvore() {
        System.out.println("A preguiça subiu em uma árvore");
    }

}
