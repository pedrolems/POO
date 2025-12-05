package q3;

public class Main {
    public static void main(String[] args) {
        VeiculoEletrico v1 = new SkateEletrico();
        v1.carregar();

        if(v1 instanceof SkateEletrico skateEletrico) {
            skateEletrico.calibrarEstabilidade();
            skateEletrico.ajustarVelocidade();
            //se tiver métodos únicos, utilize essa conversão antes de chamar o método
        }

        System.out.println("\n");

        VeiculoEletrico v2 = new OverBoard();
        v2.carregar();

        if(v2 instanceof OverBoard overBoard) {
            ((OverBoard) v2).ajustarVelocidade();
            ((OverBoard) v2).calibrarEstabilidade();
        }
    }
}
