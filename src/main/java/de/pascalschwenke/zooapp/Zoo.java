package de.pascalschwenke.zooapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Zoo {
    private final List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal a) {
        animals.add(a);
    }

    public List<Animal> getAnimals() {
        return Collections.unmodifiableList(animals);
    }

    public String makeAllSpeak() {
        StringBuilder stringbuilder = new StringBuilder();
        for (Animal a : animals) {
            stringbuilder.append(a.getName())
                    .append(" sagt: ")
                    .append(a.speak())
                    .append("\n");
        }
        return stringbuilder.toString();
    }
}