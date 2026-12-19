// Crear una clase Animal con el método makeSound(). Luego crear subclase Dog, Cat y Cow
// que sobreescriban ese metodo con sonidos diferentes. Llama al metodo desde una lista de Animal

package com.magodev.mouredev.polymorphism;

public class Animal {

    public void makeSound() {
        System.out.println("El animal hace un sonido");
    }

    public String getType() {
        return  "Animal generico";
    }
}
