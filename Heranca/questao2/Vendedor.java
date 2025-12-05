package questao2;

public class Vendedor extends Empregado {
    private double valVendas;
    private int qVendas;

    public void setValVendas(double valVendas) {
        this.valVendas = valVendas;
    }

    public Vendedor(String nome, int idd, String sexo, double sal, String matricula, double valVendas, int qVendas) {
        super(nome, idd, sexo, sal, matricula);
        if(valVendas < 0) {
            this.valVendas = 0;
        } else {
            this.valVendas = valVendas;
        }

        if(qVendas < 0) {
            this.qVendas = 0;
        } else {
            this.qVendas = qVendas;
        }
    }

    public double getValVendas() {
        return valVendas;
    }

    public int getqVendas() {
        return qVendas;
    }

    public void setqVendas(int qVendas) {
        this.qVendas = qVendas;
    }

    public String toString() {
        return super.toString() + " Valor total de vendas: " + valVendas + ". Quantidade de vendas: " + qVendas;
    }
}
