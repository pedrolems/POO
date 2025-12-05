package algfunds;

public class AlgFund1 {
    public void troca(){
        int a = 3;
        int b = 5;

        System.out.println(a + " " + b);

        int aux = a;
        a = b;
        b = aux;

        System.out.println(a + " " + b);
    }
}
