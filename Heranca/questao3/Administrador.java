package questao3;

public class Administrador extends Empregado{
    protected double ajudaDeCusto;
    protected double sal;

    public Administrador(String nome, String end, String tel, int codSetor, double salBase, double impst, double ajudaDeCusto) {
        super(nome, end, tel, codSetor, salBase, impst);
        this.ajudaDeCusto = ajudaDeCusto;
    }

    @Override
    public double calcSal() {
        sal = (salBase - (salBase*(impst/100))) + ajudaDeCusto;
        System.out.println("O salário desse administrador, após os impostos, é R$" + sal);
        return sal;
    }

    public String toString() {
        return "Nome: " + nome + " ; Endereço: " + end + " ; Telefone: " + tel + " ; Código do setor: " + codSetor + " ; Salário base: R$" + salBase + " ; Imposto sobre salário: " + impst + "% ; Ajuda de custo: R$" + ajudaDeCusto;
    }
}
