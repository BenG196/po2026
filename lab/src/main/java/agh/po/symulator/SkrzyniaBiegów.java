package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;


    public SkrzyniaBiegów(String producent, String model, int iloscBiegow){
        super (producent,model);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
    }

    public void zwiększBieg(){
        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
    }
    public void zmniejszBieg(){
        if (aktualnyBieg > 0){
            aktualnyBieg--;
        }
    }
    public void wyzerujBieg(){
        this.aktualnyBieg = 0;
    }
    public int getIloscBiegow(){return iloscBiegow;}
    public int getAktualnyBieg(){return aktualnyBieg;}

}
