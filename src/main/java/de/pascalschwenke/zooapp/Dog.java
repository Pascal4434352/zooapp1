package de.pascalschwenke.zooapp;

public class Dog extends Animal {
    private final String breed;

    public Dog(String name, Integer age, String breed){
        super(name, age);
        this.breed = breed;
    }

    @Override
    public String speak(){
        return "Woof";
    }
}

