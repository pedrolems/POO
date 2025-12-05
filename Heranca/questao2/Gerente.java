package questao2;

public class Gerente extends Empregado{
    private String nomeGerencia;

    public Gerente(String nome, int idd, String sexo, double sal, String matricula, String nomeGerencia) {
        super(nome, idd, sexo,sal,matricula);
        this.nomeGerencia = nomeGerencia;
    }

    public String getNomeGerencia() {
        return nomeGerencia;
    }

    public void setNomeGerencia(String nomeGerencia) {
        this.nomeGerencia = nomeGerencia;
    }

    public String toString() {
        return super.toString() + " Nome da gerência: " + nomeGerencia + ". Valor do INSS: R$" + super.calcINSS();
    }
}
