package q4;

public class SensorIluminacao extends SensorUrbano{
    @Override
    public void coletarDados() {
        System.out.println("Registrando nível de luminosidade...");
    }

    public void ajustarBrilho() {
        System.out.println("Ajustando brilho...");
    }
}
