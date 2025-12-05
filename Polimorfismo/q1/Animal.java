package q1;

public class Animal {
    protected String nome;
    protected int idd;
    protected String emitirSom;

    public Animal(String nome, int idd) {
        this.nome = nome;
        this.idd = idd;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdd() {
        return idd;
    }

    public void setIdd(int idd) {
        this.idd = idd;
    }

    public String getEmitirSom() {
        return emitirSom;
    }

    public void setEmitirSom(String emitirSom) {
        this.emitirSom = emitirSom;
    }

    public void emitirSom() {
        System.out.println("Emitir som");
    }

}
