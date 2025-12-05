package q6;

public class Apartamento extends Imovel{
    protected boolean piscina;

    public Apartamento(double area, short qQuartos, double preco, boolean piscina) {
        super(area, qQuartos, preco);
        this.piscina = piscina;
    }

    public double precoVenda(double precoVenda) {
        if(area > 300 || piscina) {
            precoVenda = preco + (preco*0.5);
        } else {
            precoVenda = preco + (preco*0.1);
        }
        return precoVenda;
    }
}
