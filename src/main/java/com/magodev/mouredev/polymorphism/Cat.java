// Crear una clase Animal con el método makeSound(). Luego crear subclase Dog, Cat y Cow
// que sobreescriban ese metodo con sonidos diferentes. Llama al metodo desde una lista de Animal


package com.magodev.mouredev.polymorphism;

public class Cat extends Animal{

    @Override
    public void makeSound() {
        System.out.println("Miauu");
    }

    @Override
    public String getType() {
        return "Gato";
    }
}
