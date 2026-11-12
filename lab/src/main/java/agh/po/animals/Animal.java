package agh.po.animals;

public abstract class Animal {
    String name;
    public int legs;
    public abstract void makeSound();
    public abstract String getDescription();
    public int getLegs() {
        return legs;
    }

}


