package de.pascalschwenke.zooapp;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        Dog Hund1 = new Dog("Oskar", 10, "Golden Retriever");
        zoo.addAnimal(Hund1);

        Cat Katze1 = new Cat("Maxi", 6, "Outdoor");
        zoo.addAnimal(Katze1);

        System.out.println(zoo.makeAllSpeak());
    }
}