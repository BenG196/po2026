package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY){
        x += deltaX;
        y += deltaY;
    }

    public String getPozycja(){
        return "(" + x + ", " + y + ")";
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void przemieść(double dt, double V, Pozycja cel){
        double dx = cel.getX() - this.x;
        double dy = cel.getY() - this.y;
        double odległość = Math.sqrt(dx * dx + dy * dy);

        if (odległość == 0) {
            return;
        }

        double krok = V * dt;

        if (krok >= odległość){
            this.x = cel.getX();
            this.y = cel.getY();
        } else {
            this.x += krok / odległość * dx;
            this.y += krok / odległość * dy;
        }
    }
}