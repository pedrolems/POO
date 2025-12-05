package exerciciobacana4;

public class Turma {
    private byte tam;
    private String[] nomes;
    private byte[] idd;
    private float[] med;

    public Turma(byte tam, String[] nomes, byte[] idd, float[] med) {
        if(tam == 0) {
            this.tam = 1;
        } else {
            this.tam = tam;
        }
        this.nomes = nomes;
        this.idd = idd;
        this.med = med;
    }

    public byte getTam() {
        return tam;
    }

    public void setTam(byte tam) {
        this.tam = tam;
    }

    public String[] getNomes() {
        return nomes;
    }

    public void setNomes(String[] nomes) {
        this.nomes = nomes;
    }

    public byte[] getIdd() {
        return idd;
    }

    public void setIdd(byte[] idd) {
        this.idd = idd;
    }

    public float[] getMed() {
        return med;
    }

    public void setMed(float[] med) {
        this.med = med;
    }

    byte velho;
    public void iddMaisVelho() {
        velho = 0;
        for(byte i = 0 ; i < tam ; i++) {
            if(idd[i] > velho) {
                velho = idd[i];
            }
        }
    }

    String novo;
    byte nov = 100;

    public void nomMaisNovo() {
        for(byte i = 0 ; i < tam ; i++) {
            if(nov > idd[i]) {
                novo = nomes[i];
                nov = idd[i];
            }
        }
    }

    byte apv = 0;
    public void apvTurma() {
        for(byte i = 0 ; i < tam ; i++) {
            if(med[i] >= 7) {
                apv++;
            }
        }
    }

    public void mostra() {
        System.out.println("O aluno mais velho possui " + velho);
        System.out.println("O nome do aluno mais novo é " + novo);
        System.out.println("A quantidade de alunos aprovados foi " + apv);
    }
}
