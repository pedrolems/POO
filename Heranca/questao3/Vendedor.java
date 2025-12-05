package questao3;

public class Vendedor extends Empregado {
    protected double valVendas;
    protected double comissao;
    protected double sal;

    public Vendedor(String nome, String end, String tel, int codSetor, double salBase, double impst, double valVendas, double comissao) {
        super(nome, end, tel, codSetor, salBase, impst);
        this.valVendas = valVendas;
        this.comissao = comissao;
    }

    @Override
    public double calcSal() {
        sal = (salBase - (salBase*(impst/100))) + (valVendas*(comissao/100));
        System.out.println("O salário deste vendedor, após a aplicação dos impostos, é " + sal);
        return sal;
    }

    public String toString() {
        return "Nome: " + nome + " ; Endereço: " + end + " ; Telefone: " + tel + " ; Código do setor: " + codSetor + " ; Salário base: R$" + salBase + " ; Imposto sobre salário: " + impst + "% ; Valor vendido: " + valVendas + " ; Comissão: " + comissao + "%";
    }
}

