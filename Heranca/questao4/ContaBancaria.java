public class ContaBancaria {
    private String numConta;
    private float saldo;
    private String titular;

    public ContaBancaria(String numConta, float saldo, String titular) {
        this.numConta = numConta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void mostra() {
        System.out.println("Número da conta: " + numConta);
        System.out.println("Saldo disponível: R$" +saldo);
        System.out.println("Nome do titulatr: " + titular);
    }
}
