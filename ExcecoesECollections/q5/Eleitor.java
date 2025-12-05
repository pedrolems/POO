package q5;

public class Eleitor {
    private String cpf;
    private int anoNasc;
    private byte voto;

    public Eleitor(String cpf, int anoNasc, byte voto) {
        this.cpf = cpf;
        this.anoNasc = anoNasc;
        this.voto = voto;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getAnoNasc() {
        return anoNasc;
    }

    public void setAnoNasc(int anoNasc) {
        this.anoNasc = anoNasc;
    }

    public byte getVoto() {
        return voto;
    }

    public void setVoto(byte voto) {
        this.voto = voto;
    }

    @Override
    public String toString() {
        return "CPF: " + cpf +
                "\nAno de nascimento: " + anoNasc +
                "\nVoto: " + voto;
    }
}
