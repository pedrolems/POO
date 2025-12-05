package q3;

public class SkateEletrico extends VeiculoEletrico{
    @Override
    public void carregar() {
        System.out.println("Skate elétrico carregando - Tempo estimado: 2h");
    }

    public void ajustarVelocidade() {
        System.out.println("Ajusrando a velocidade do skate elétrico");
    }

    public void calibrarEstabilidade() {
        System.out.println("Calibrando a estabilidade do skate elétrico");
    }
}
