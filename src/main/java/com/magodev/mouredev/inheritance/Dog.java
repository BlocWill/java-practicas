// Crear una clase Animal con el método makeSound().
// Hacer que Dog diga "Woof" y que Cat diga "Meow" sobreescribiendo ese metodo.

package com.magodev.mouredev.inheritance;

public class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Woof");
    }
}
