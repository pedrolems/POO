package q6;

public class Casa extends Imovel{
    protected boolean quintal;

    public Casa(double area, short qQuartos, double preco, boolean quintal) {
        super(area, qQuartos, preco);
        this.quintal = quintal;
    }

    public double precoVenda(double precoVenda) {
        if(qQuartos > 4 || quintal) {
            precoVenda = preco + (preco*0.3);
        } else {
            precoVenda = preco + (preco*0.15);
        }
        return precoVenda;
    }
}
