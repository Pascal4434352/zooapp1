package de.pascalschwenke.zooapp;

public abstract class Animal {
    protected String name;
    protected Integer age;

    public Animal(String name, Integer age){
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Der Name darf nicht leer oder null sein.");
        }

        if (age <= 0 ){
            throw new IllegalArgumentException("Das Alter darf nicht kleiner als 0 sein.");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public abstract String speak();
}