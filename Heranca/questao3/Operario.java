package questao3;

public class Operario extends Empregado{
    protected double valProd;
    protected double comissao;
    protected double sal;

    public Operario(String nome, String end, String tel, int codSetor, double salBase, double impst, double valProd, double comissao) {
        super(nome, end, tel, codSetor, salBase, impst);
        this.valProd = valProd;
        this.comissao = comissao;
    }

    @Override
    public double calcSal() {
        sal = (salBase - (salBase*(impst/100))) + (valProd*(comissao/100));
        System.out.println("O salário desse operário, após a aplicação de impostos, é R$" + sal);
        return sal;
    }

    public String toString() {
        return "Nome: " + nome + " ; Endereço: " + end + " ; Telefone: " + tel + " ; Código do setor: " + codSetor + " ; Salário base: R$" + salBase + " ; Imposto sobre salário: " + impst + "% ; Valor produzido: R$" + valProd + " ; Comissão: " + comissao + "%";
    }
}
