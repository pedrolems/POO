package exercicio7;

public class Produto {
    String codigo;
    String nome;
    float preco;
    int quantidade;
    int vendas;
    int qestoque;
    float valorestq;
    int compra;

    String categoria;



    public int vender() {
        qestoque = quantidade - vendas;
        return qestoque;
    }

    public int comprarProdut() {
        quantidade += compra;
        return quantidade;
    }

    public float precoEstq() {
        valorestq = preco*quantidade;
        if(categoria.equals("eletrônico")) {
            valorestq += (float) (valorestq*0.15);
        } else if (categoria.equals("vestuário")) {
            valorestq += (float) (valorestq*0.1);
        } else if(categoria.equals("alimento")) {
            valorestq -= (float) (valorestq*0.05);
        }
        return valorestq;
    }

    public String toString() {
        return "O código do produto é " + codigo + ", sendo nomeado como " + nome + " e o valor de seu estoque total é de " + valorestq + ". Após ter vendido uma quantidade de " + vendas + " produtos, o estoque ficou com " + qestoque + " produtos restando.";
    }
}
