package exercicio5;

public class Person {
    //Informações básicas da pessoa
    String name;
    short anonasc;
    float peso;
    float altura;

    public String nome() {
        return name;
    }

    public short ano() {
        return anonasc;
    }

    public float pes() {
        return peso;
    }

    public float alt() {
        return altura;
    }

    //Cálculos com as informações recebidas

    float imc;
    int idd;
    float agua;

    public float indiceMassa() {
        imc = peso/(altura*altura);
        return imc;
    }

    public int idade() {
        idd = 2025 - anonasc;
        return idd;
    }

    public float ingestAgua() {
        agua = (peso*75)/1000;
        return agua;
    }

    public String toString() {
        return "O seu nome é " + name + ", nasceu no ano de " + anonasc + ", pesa " + peso + " e tem " + altura + "m de altura. Seu IMC é " + imc + ", sua idade é " + idd + " e deve beber " + agua + "L de água por dia.";
    }
}
