package q3;

public class OverBoard extends VeiculoEletrico{
    @Override
    public void carregar() {
        System.out.println("Overboard carregando - Tempo estimado: 1h30min");
    }

    public void ajustarVelocidade() {
        System.out.println("Ajustando a velocidade do overboard");
    }

    public void calibrarEstabilidade() {
        System.out.println("Calibrando a estabilidade do overboard");
    }
}
