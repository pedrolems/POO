public class Moto extends Veiculo{
    private byte cilindradas;

    public Moto(String marca, String modelo, short ano, byte cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    public byte getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(byte cilindradas) {
        this.cilindradas = cilindradas;
    }

    public void mostra() {
        super.mostra();
        System.out.println("Cilindradas: " + cilindradas);
        System.out.println("Tipo: Moto");
    }
}
