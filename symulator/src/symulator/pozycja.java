package symulator;

public class pozycja {
    protected double x;
    protected double y;
    public pozycja(double x, double y)
    {
        this.x =x;
        this.y = y;
    }
    skrzynia_biegow skrzynia;
    silnik silnik;
    String getPozycja()
    {
        return ("Aktualna pozycja: " + String.valueOf(x) + " " + String.valueOf(y));
    }
    void ZmianaPozycji(pozycja cel, double dt)
    {
        double v = 0.02*silnik.obroty*skrzynia.aktualny_bieg;
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        if (odleglosc == 0 || v <= 0) {
            return;
        }

        double krok = v * dt;


        if (krok >= odleglosc)
        {
            this.x = cel.x;
            this.y = cel.y;
        }
        else
        {
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
        
        
    
    }
    double getX() {
        return x;}
    double getY() {
        return y;}

    public void Zma(double v, int i, pozycja cel) {
    }
}
