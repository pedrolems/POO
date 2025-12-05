package q6;

import java.util.Scanner;

public class Imobiliaria {
    double precoTotal = 0;
    int qCasa = 0;
    int qApto = 0;
    double precoMaior = 0;

    public void registroImoveis() {
        Scanner s = new Scanner(System.in);

        System.out.println("Quantos imóveis você quer registrar?");
        int q = s.nextInt();

        Imovel []imoveis = new Imovel[q];

        for(int i = 0 ; i < imoveis.length ; i++) {
            System.out.println("Qual imóvel deseja criar? 1 - Casa ; 2 - Apartamento");
            byte op = s.nextByte();

            if(op == 1) {
                System.out.println("Informe a área da casa em metros quadrados: ");
                double area = s.nextDouble();

                System.out.println("Informe a quantidade de quartos da casa: ");
                short qQuartos = s.nextShort();

                System.out.println("Informe o preço inicial da casa em reais: ");
                double preco = s.nextDouble();

                System.out.println("Informe se a casa possui quintal ou não: (True/False)");
                boolean quintal = s.nextBoolean();

                Imovel imovel = new Casa(area,qQuartos,preco,quintal);
                if(imovel instanceof Casa casa) {
                    System.out.println("O preço de venda da casa é " + casa.precoVenda(preco));
                    precoTotal = precoTotal + casa.precoVenda(preco);
                    if(casa.precoVenda(preco) > precoMaior) {
                        precoMaior = casa.precoVenda(preco);
                    }
                }

                qCasa++;

            } else if(op == 2) {
                System.out.println("Informe a área do apartamento em metros quadrados: ");
                double area = s.nextDouble();

                System.out.println("Informe a quantidade de quartos do apartamento: ");
                short qQuartos = s.nextShort();

                System.out.println("Informe o preço inicial do apartamento em reais: ");
                double preco = s.nextDouble();

                System.out.println("Informe se o apartamento possui piscina externa ou não: (True/False)");
                boolean quintal = s.nextBoolean();

                Imovel imovel = new Apartamento(area,qQuartos,preco,quintal);
                if(imovel instanceof Apartamento apartamento) {
                    System.out.println("O preço de venda da casa é " + apartamento.precoVenda(preco));
                    precoTotal = precoTotal + apartamento.precoVenda(preco);
                    if(apartamento.precoVenda(preco) > precoMaior) {
                        precoMaior = apartamento.precoVenda(preco);
                    }
                }

                qApto++;

            }
        }
    }

    public void mediaPrecos() {
        double media = precoTotal/(qApto+qCasa);
        System.out.println("\nMédia de preços de compra: " + media);
    }

    public void quantCasas() {
        System.out.println("Quantidade de casas: " + qCasa);
    }

    public void quantApto() {
        System.out.println("Quantidade de casas: " + qApto);
    }

    public void maiorPreco() {
        System.out.println("Maior preço dentre todos os imóveis: " + precoMaior);
    }
}
