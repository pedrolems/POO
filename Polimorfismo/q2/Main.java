package q2;

public class Main {
    public static void main(String[] args) {
        Transporte t1 = new BicicletaEletrica();
        t1.mover();

        if(t1 instanceof BicicletaEletrica b) {
            b.mover();
        }

        Transporte t2 = new PatineteEletrico();
        t2.mover();

        if(t2 instanceof PatineteEletrico p) {
            p.mover();
        }
    }


}
