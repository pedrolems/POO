package q4;

public class SensorQualidadeAr extends SensorUrbano{
    @Override
    public void coletarDados() {
        System.out.println("Coletando dados de poluição do ar...");
    }

    public void alertaPoluicao() {
        System.out.println("Alerta: alto nível de poluição");
    }
}
