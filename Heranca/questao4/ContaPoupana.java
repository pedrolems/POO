public class ContaPoupana extends ContaBancaria{
    private float rend;
    private float mont;

    public ContaPoupana(String numConta, float saldo, String titular, float rend) {
        super(numConta, saldo, titular);
        this.rend = rend;
    }

    public float getRend() {
        return rend;
    }

    public void setRend(float rend) {
        this.rend = rend;
    }

    public float getMont() {
        return mont;
    }

    public void setMont(float mont) {
        this.mont = mont;
    }

    public float rendiMontante() {
        this.mont = getSaldo()+(getSaldo()*(rend/100));
        return this.mont;
    }

    public void mostra() {
        super.mostra();
        float montante = rendiMontante();
        System.out.println("A conta está rendendo " + rend + "% ao mês.");
        System.out.println("O montante no mês que vem será de R$" + montante);
    }
}
