package h1;

public class Bruch {
    public int zaehler, nenner;

    public Bruch(int zaehler, int nenner){
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y){
        int r = 1;
        while(y != 0){
            r = y;
            y = x%y;
            x = r;
        }
        return x;
    }

    public void shorten(){
        int ggT = ggT(zaehler, nenner);
        zaehler /= ggT;
        nenner /= ggT;
    }

    public boolean hasSameValueAs(Bruch b){
        Bruch h = new Bruch(b.zaehler, b.nenner);
        Bruch i = new Bruch(this.zaehler, this.nenner);
        h.shorten();
        i.shorten();
        if (i.zaehler == h.zaehler && i.nenner == h.nenner){
            return true;
        } else {
            return false;
        }

    }
}
