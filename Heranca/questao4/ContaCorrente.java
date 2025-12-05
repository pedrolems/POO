public class ContaCorrente extends ContaBancaria{
    private float limite;

    public ContaCorrente(String numConta, float saldo, String titular, float limite){
        super(numConta, saldo, titular);
        if(limite > saldo) {
            this.limite = saldo;
            System.out.print("\n !Saldo insufiente, limite reajustado! \n");
        } else {
            this.limite = limite;
        }
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        if(limite > getSaldo()) {
            this.limite = getSaldo();
            System.out.print(" !Saldo insufiente, limite reajustado! ");
        } else {
            this.limite = limite;
        }
    }

    public void mostra() {
        super.mostra();
        System.out.println("O limite do cartão é R$" + limite + "\n");
    }
}
