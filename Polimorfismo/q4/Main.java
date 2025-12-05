package q4;

public class Main {
    public static void main(String[] args) {
        SensorUrbano s1 = new SensorQualidadeAr();
        s1.coletarDados();

        if(s1 instanceof SensorQualidadeAr sensorQualidadeAr) {
            sensorQualidadeAr.alertaPoluicao();
        }

        SensorUrbano s2 = new SensorIluminacao();
        s2.coletarDados();

        if(s2 instanceof SensorQualidadeAr sensorQualidadeAr) {
            sensorQualidadeAr.coletarDados();
        }

        SensorUrbano s3 = new SensorTrafego();
        s3.coletarDados();

        if(s3 instanceof SensorTrafego sensorTrafego) {
            sensorTrafego.detectarCongestionamento();
        }
    }
}
