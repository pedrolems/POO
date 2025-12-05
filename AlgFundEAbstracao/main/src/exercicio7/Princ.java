package exercicio7;

public class Princ {
    public static void main(String[] args) {
        Produto p =  new Produto();

        p.codigo = "12345";
        p.nome = "Ventilador";
        p.categoria = "eletrônico";
        p.preco = 90f;
        p.quantidade = 160;
        p.vendas = 100;

        p.vender();
        p.comprarProdut();
        p.precoEstq();

        System.out.println(p);
    }
}
