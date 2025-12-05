package questao2;

public class Empregado extends Pessoa {
    private double sal;
    private String matricula;
    private double inss;

    public Empregado(String nome, int idd, String sexo, double sal, String matricula) {
        super(nome, idd, sexo);
        if(sal <= 0) {
            this.sal = 1518;
        } else {
            this.sal = sal;
        }
        this.matricula = matricula;
    }

    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getInss() {
        return inss;
    }

    public void setInss(double inss) {
        this.inss = inss;
    }

    public double calcINSS() {
        if(sal <= 1518 ) {
            inss = sal*(7.5/100);
        } else if(sal > 1518 && sal <= 2793.88) {
            inss = sal*((double)9/100);
        } else if(sal > 2793.88 && sal <= 4190.83) {
            inss = sal*((double)12/100);
        } else if(sal > 4190.83) {
            inss = sal*((double)14/100);
        }
        return inss;
    }

    public String toString() {
        return super.toString() + " Salário: R$" + sal + ". Matrícula: " + matricula;
    }
}
