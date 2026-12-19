package com.magodev.mouredev.polymorphism;

public class Horse extends Animal{

    @Override
    public void makeSound() {
        System.out.println("hiiii ");
    }

    @Override
    public String getType() {
        return "Caballo";
    }
}
