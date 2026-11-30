package agh.po.symulator;


public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty){
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }
    public void uruchom(){
        this.obroty = 1000;
    }
    public void zatrzymaj(){
        this.obroty = 0;
    }
    public void zwiększObroty(int noweObroty){
        if (obroty + noweObroty <= maxObroty){
            obroty+=noweObroty;
        }
    }

    public int getMaxObroty (){
        return maxObroty;
    }
    public int getObroty(){return obroty;}
}
