package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzęgło sprzęglo;

    public SkrzyniaBiegów(String producent, String model, int iloscBiegow,Sprzęgło sprzęgło){
        super (producent,model);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
        this.sprzęglo = sprzęgło;
    }

    public void zwiększBieg(){
        if ( sprzęglo.isStanSprzęgła() == true && aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
    }
    public void zmniejszBieg(){
        if ( sprzęglo.isStanSprzęgła() == true && aktualnyBieg > 0){
            aktualnyBieg--;
        }
    }
    public void wyzerujBieg(){
        if (sprzęglo.isStanSprzęgła() == true) {
            this.aktualnyBieg = 0;
        }
    }
    public int getIloscBiegow(){return iloscBiegow;}
    public int getAktualnyBieg(){return aktualnyBieg;}

}
