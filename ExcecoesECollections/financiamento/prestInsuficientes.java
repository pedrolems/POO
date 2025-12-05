package financiamento;

public class prestInsuficientes extends Exception{
    @Override
    public String getMessage() {
        return "Quantidade de prestações insuficientes!";
    }
}
