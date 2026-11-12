package agh.po.zadania;
import  agh.po.animals.*;
import  java.util.Random;
public class Zoo {
    Animal[] animals = new Animal[100];


    public static void main(String[] args) {
        Zoo mojeZoo = new Zoo();
        for (int i = 0; i < mojeZoo.animals.length; i++) {
            Animal animal = mojeZoo.animals[i];
            int legs = animal.getLegs();     // Do Zadania 3
            animal.getDescription();         // Do Zadania 2
            animal.makeSound();              // Do Zadania 4 i 5
        }
        System.out.println(mojeZoo.SumaNog());
    }

    public Zoo(){
        Random random = new Random();
        for(int i =0; i < animals.length; i++){
            int losowanie = random.nextInt(3);

            if (losowanie == 0){
                animals[i] = new Parrot("Papuga");
            }
            if (losowanie == 1){
                animals[i] = new Dog("Pies");
            }
            if (losowanie == 2){
                animals[i] = new Snake("Wonsz");
            }

        }
    }

    public int SumaNog() {
    int suma = 0;
    for (int i = 0; i < animals.length; i++){
        suma = suma + animals[i].legs;
    }
    return suma;
    }
}
