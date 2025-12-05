package q5;

public class Cachorro extends Animal{
    protected boolean corre;

    public Cachorro(String nome, int idd, boolean corre) {
        super(nome, idd);
        this.corre = corre;
    }

    public void correr() {
        if(corre) {
            System.out.println("O cachorro está correndo!");
        } else {
            System.out.println("O cachorro não está correndo!");
        }
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au");
    }
}
