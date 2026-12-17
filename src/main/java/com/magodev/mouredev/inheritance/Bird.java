// Crear una clase Bird con el método fly(). Luego crear Eagle que sobre escriba fly()
// pero también llame al método original con super.fly

package com.magodev.mouredev.inheritance;

public class Bird extends Animal{

    @Override
    public void makeSound() {
        System.out.println("Pio Pio");
    }

    public void fly() {
        System.out.println("El ave esta volando");
    }
}
