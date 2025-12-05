package q5;

public class Animal {
    protected String nome;
    protected int idd;

    public Animal(String nome, int idd) {
        this.nome = nome;
        this.idd = idd;
    }

    public void emitirSom() {
        System.out.println("Emitindo som...");
    }
}
