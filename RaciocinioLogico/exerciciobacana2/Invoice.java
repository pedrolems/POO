package exerciciobacana2;

public class Invoice {
    private String cod;
    private int q;
    private float val;

    public Invoice(String cod, int q, float val) {
        this.cod = cod;
        if(q < 0) {
            this.q = 0;
        } else{
            this.q = q;
        }

        if(val < 0) {
            this.val = 0;
        } else {
            this.val = val;
        }
    }

    public String getCod() {
        return cod;
    }

    public void setCod() {
        this.cod = cod;
    }

    public int getQ() {
        return q;
    }

    public void setq(int q) {
        if(q < 0 ) {
            this.q = 0;
        } else {
            this.q = q;
        }
    }

    public float getVal() {
        return val;
    }

    public void setVal(float val){
        if(val < 0 ) {
            this.val = 0;
        } else {
            this.val = val;
        }
    }

    public double calcFat(double fat) {
        fat = val*q;
        return fat;
    }
}
