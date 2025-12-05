public class Veiculo {
    private String marca;
    private String modelo;
    private short ano;

    public Veiculo(String marca, String modelo, short ano) {
        this.marca = marca;
        this.modelo = modelo;
        if(ano > 2025) {
            this.ano = 2025;
        } else {
            this.ano = ano;
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public short getAno() {
        return ano;
    }

    public void setAno(short ano) {
        if(ano > 2025) {
            this.ano = 2025;
        } else {
            this.ano = ano;
        }
    }

    public void mostra() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}
