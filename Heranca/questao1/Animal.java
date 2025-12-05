package questao1;

public class Animal {
    private String nome;
    private float peso;

    public Animal(String nome, float peso) {
        this.nome = nome;
        if(peso <= 0) {
            this.peso = 1;
        } else {
            this.peso = peso;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        if(peso <= 0) {
            this.peso = 1;
        } else {
            this.peso = peso;
        }
    }

    public void mostra() {
        System.out.println("Nome: " + nome);
        System.out.println("Peso: " + peso);
    }

}
