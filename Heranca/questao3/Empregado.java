package questao3;

public abstract class Empregado extends Pessoa{
    protected int codSetor;
    protected double salBase;
    protected double impst;

    public Empregado (String nome, String end, String tel, int codSetor, double salBase, double impst) {
        super(nome, end, tel);
        this.codSetor = codSetor;
        this.salBase = salBase;
        this.impst = impst;
    }

    public abstract double calcSal();

}
