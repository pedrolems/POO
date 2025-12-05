package exerciciodaora;

public class Empregado {
    private String nome;
    private String sobrenome;
    private float sal;

    public Empregado(String nome, String sobrenome, float sal) {
        if(sal < 0) {
            this.sal = 0;
        } else{
            this.sal = sal;
        }
        this.nome = nome;
        this.sobrenome = sobrenome;
    }


    public String getNome() {
        return nome;
    }

    public void setNome() {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome() {
        this.sobrenome = sobrenome;
    }

    public float getSal() {
        return sal;
    }

    public void setSal(float sal) {
        if(sal < 0) {
            this.sal = 0;
        } else{
            this.sal = sal;
        }

    }

    public void fornAument() {
        sal *= 1.1f;
    }


}
