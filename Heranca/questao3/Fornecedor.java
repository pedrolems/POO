package questao3;

public class Fornecedor extends Pessoa{
    protected double valCredit;
    protected double valDivida;
    protected double saldo;

    public Fornecedor(String nome, String end, String tel, double valCredit, double valDivida) {
        super(nome, end, tel);
        this.valCredit = valCredit;
        this.valDivida = valDivida;
    }

    public double calcSaldo() {
        saldo = valCredit - valDivida;
        System.out.println("O saldo disponível deste fornecedor é " + saldo);
        return saldo;
    }

    public String toString() {
        return "Nome: " + nome + " ; Endereço: " + end + " ; Telefone: " + tel + " ; Crédito disponível: R$" + valCredit + " ; Dívida: R$" + valDivida;
    }


}
