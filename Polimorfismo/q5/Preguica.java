package q5;

public class Preguica extends Animal{
    protected boolean escala;

    public Preguica(String nome, int idd, boolean escala) {
        super(nome, idd);
        this.escala = escala;
    }

    public void escalar() {
        if(escala) {
            System.out.println("A preguiça está escalando!");
        } else {
            System.out.println("A preguiça não está escalando!");
        }
    }

    @Override
    public void emitirSom() {
        System.out.println("Aiíiiii");
    }
}
