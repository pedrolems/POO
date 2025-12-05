package questao2;

public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Pedro", 25, "Masculino", 2000, "12345", "Manutenção");
        System.out.println(g);

        Vendedor v = new Vendedor("Josias", 28, "Masculino", 0, "67890", 600, 3);
        System.out.println(v);

        Cliente c = new Cliente("Creuza", 60, "Feminino", 300, 1965);
        System.out.println(c);
    }
}
