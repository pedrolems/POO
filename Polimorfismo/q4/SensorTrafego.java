package q4;

public class SensorTrafego extends SensorUrbano{
    @Override
    public void coletarDados() {
        System.out.println("Monitorando fluxo de veículos...");
    }

    public void detectarCongestionamento() {
        System.out.println("Alerta: congestionamento detectado...");
    }
}
