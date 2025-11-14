package de.pascalschwenke.zooapp;

public class Cat extends Animal {
    private final String IsInDoor;

    public Cat(String name, Integer age, String IsInDoor){
        super(name, age);

        this.IsInDoor = IsInDoor;
    }

    @Override
    public String speak(){
        return "Miau";
    }
}
