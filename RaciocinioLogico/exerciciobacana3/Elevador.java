package exerciciobacana3;

public class Elevador {
    private short andatual;
    private short totandar ;
    private byte cap;
    private byte presen;

    public short getAndatual() {
        return andatual;
    }

    public Elevador(short andatual, short totandar, byte cap, byte presen) {
        this.andatual = 0;
        this.totandar = totandar;
        this.cap = cap;
        this.presen = 0;
    }

    public void setAndatual(short andatual) {
        if(andatual < 0) {
            this.andatual = 0;
        } else {
            this.andatual = andatual;
        }
    }

    public short getTotandar() {
        return totandar;
    }

    public void setTotandar(short totandar) {
        this.totandar = totandar;
    }

    public byte getCap() {
        return cap;
    }

    public void setCap(byte cap) {
        this.cap = cap;
    }

    public byte getPresen() {
        return presen;
    }

    public void setPresen (byte presen) {
        if(presen < 0) {
            this.presen = 0;
        } else {
            this.presen = presen;
        }
    }

    public void acrescPessoa() {
        if(presen < cap) {
            presen += 1;
        } else {
            System.out.println("O elevador está lotado!");
        }
    }

    public void removPessoa() {
        if(presen > 0) {
            presen -= 1;
        } else {
            System.out.println("O elevador está vazio!");
        }
    }

    public void sobAndar() {
        if(andatual == totandar) {
            System.out.println("Elevador está no último andar!");
        } else {
            andatual += 1;
        }
    }

    public void descAndar() {
        if(andatual == 0) {
            System.out.println("O elevador está no térreo!");
        } else {
            andatual -= 1;
        }
    }
}
