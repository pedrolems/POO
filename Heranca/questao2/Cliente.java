package questao2;

public class Cliente extends Pessoa{
    private double valDivida;
    private int anoNasc;

    public Cliente(String nome, int idd, String sexo, double valDivida, int anoNasc) {
        super(nome,idd,sexo);
        this.valDivida = valDivida;
        this.anoNasc = anoNasc;
    }

    public double getValDivida() {
        return valDivida;
    }

    public void setValDivida(double valDivida) {
        this.valDivida = valDivida;
    }

    public int getAnoNasc() {
        return anoNasc;
    }

    public void setAnoNasc(int anoNasc) {
        this.anoNasc = anoNasc;
    }

    public String toString() {
        return super.toString() + " Dívida do cliente: R$" + valDivida + ". Ano de nascimento: " + anoNasc;
    }
}
