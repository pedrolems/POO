package questao2;

public class Pessoa {
    private String nome;
    private int idd;
    private String sexo;

    public Pessoa(String nome, int idd, String sexo) {
        this.nome = nome;
        if(idd <= 0) {
            this.idd = 1;
        } else {
            this.idd = idd;
        }
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdd() {
        return idd;
    }

    public void setIdd(int idd) {
        this.idd = idd;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String toString() {
        return "Nome: " + nome + ". Idade: " + idd + ". Sexo: " + sexo;
    }
}
