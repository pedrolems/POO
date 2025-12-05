package exercicio5;

public class Princ {
    public static void main(String[] args) {
        Person p = new Person();

        p.name = "Pedro Lemos";
        p.anonasc = 2006;
        p.peso = 70f;
        p.altura = 1.75f;

        p.indiceMassa();
        p.idade();
        p.ingestAgua();

        System.out.println(p);
    }
}


