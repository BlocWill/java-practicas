package com.magodev.mouredev.polymorphism;

import java.util.ArrayList;
import java.util.List;

public class PolymorphismExercises {
    public static void main(String[] args) {

        // Polimorfismo con lista de Animal
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Cow());

        for (Animal animal : animals) {
            animal.makeSound();
        }

    }
}
