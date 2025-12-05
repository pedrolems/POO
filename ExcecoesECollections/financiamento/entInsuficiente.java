package financiamento;

public class entInsuficiente extends Exception{
    @Override
    public String getMessage() {
        return "A entrada deve ser pelo menos 20% do valor total!";
    }
}
