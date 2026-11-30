package agh.po.symulator;


public class Main {
    public static void main(String[] args){
        Silnik silnik = new Silnik("BMW", "Jakiś", 8000);
        Sprzęgło sprzegło = new Sprzęgło("FajneSprzegla", "Model1");
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("Byle co", "T800", 8, sprzegło);

        Pozycja pozycja = new Pozycja(0.0,0.0);
        Samochód samochód = new Samochód(silnik, skrzynia, sprzegło, pozycja);



        samochód.włącz();

        skrzynia.zwiększBieg();
        skrzynia.zmniejszBieg();
        skrzynia.zwiększBieg();
        skrzynia.zwiększBieg();
        sprzegło.wciśnij();

        System.out.println("Obroty silnika: " + silnik.getObroty());
        System.out.println("Aktualny bieg: " + skrzynia.getAktualnyBieg());
        System.out.println("Sprzęgło wciśnięte: " + sprzegło.isStanSprzęgła());


    }



}
