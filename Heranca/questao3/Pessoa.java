package questao3;

public abstract class Pessoa {
    protected String nome;
    protected String end;
    protected String tel;

    public Pessoa(String nome, String end, String tel) {
        this.nome = nome;
        this.end = end;
        this.tel = tel;
    }

}