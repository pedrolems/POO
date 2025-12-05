package exerciciobacana4;

public class Main {
    public static void main(String[] args) {
        Turma t = new Turma((byte)5 , new String[]{"Pedro" , "Renan" , "Gabriel" , "Pedro" , "Jose" }, new byte[] {18, 17, 22, 15, 20}, new float[] {10f, 7.8f, 4.3f, 2.5f, 5.2f});

        t.iddMaisVelho();
        t.nomMaisNovo();
        t.apvTurma();

        t.mostra();
    }
}
