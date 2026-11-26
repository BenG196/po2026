package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;


    public SkrzyniaBiegów(String producent, String model, int iloscBiegow){
        super (producent,model);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
    }

    public void zwiększeBieg(){
        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
    }
    public void zmniejszBieg(){
        if (aktualnyBieg > 0){
            aktualnyBieg--;
        }
    }

}
