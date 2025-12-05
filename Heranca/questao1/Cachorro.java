package questao1;

public class Cachorro extends Animal{
    private String raca;

    public Cachorro(String nome, float peso, String raca) {
        super(nome, peso);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void mostra() {
        super.mostra();
        System.out.println("Raça: " + raca + "\n");
    }

}
