package exercicio6;

public class Conta {
    String cpf;
    short numbanco;
    float saldo;

    public String numCPF() {
        return cpf;
    }

    public short numeroB() {
        return numbanco;
    }

    public float saldoConta() {
        return saldo;
    }

    float bonif;
    float saq;
    float dep;
    boolean verif;
    String espec;

    public boolean verifCliente() {
        if (saldo >= 10000) {
            verif = true; // Cliente é especial se tiver 10.000 ou mais de saldo
            espec = "é especial";
        } else {
            verif = false;
            espec = "não é especial";
        }
        return verif;
    }

    public float bonifConta() {
        if(verif) {
            bonif = saldo*0.1f;
        } else {
            bonif = saldo*0.05f;
        }
        return bonif;
    }

    public float saqConta() {
        saq -= saldo;
        return saq;
    }

    public float depConta() {
        dep += saldo;
        return dep;
    }

    public String toString() {
        return "O CPF do cliente é " + cpf + ". O número da sua conta é " + numbanco + ". Seu saldo é " + saldo + ". Este cliente " + espec + " e sua bonificação é de R$" + bonif;
    }
}
