public class Carro extends Veiculo{
    private byte numPortas;

    public Carro(String marca, String modelo, short ano, byte numPortas) {
        super(marca,modelo,ano);
        this.numPortas = numPortas;
    }

    public byte getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(byte numPortas) {
        this.numPortas = numPortas;
    }

    public void mostra() {
        super.mostra();
        System.out.println("Número de portas: " + numPortas);
        System.out.println("Tipo: Carro\n");
    }
}
