package q4;

import java.util.Scanner;

public class ContaBancaria {
    private double saldo;
    private double limite;

    public ContaBancaria(double saldo, double limite) {
        this.saldo = saldo;
        this.limite = limite;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    public double getSaldoComLimite() {
        return saldo+limite;
    }

    public boolean saque(double val) throws Exception {
        boolean deuCerto = false;
        double saldoComLimite = saldo + limite;
        try{
            saldo -= val;
            deuCerto = true;
        } catch(Exception e) {
            if(val > saldo) {
                throw new Exception("Seu saldo é menor que o valor solicitado para saque!");
            }
        }

        System.out.println("Saldo atual da conta com o limite: " + saldoComLimite);
        return deuCerto;
    }

    public void depositar(double val) {
        saldo += val;
        System.out.println("Saldo após depositar: " + saldo);
    }


}
