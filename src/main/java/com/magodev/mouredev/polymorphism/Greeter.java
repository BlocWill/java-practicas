// Crear una clase Greeter con dos metodos greet().
// Uno que salude con "Hello", y otro que reciba un nombre y salude con "Hello, [nombre]"

package com.magodev.mouredev.polymorphism;

public class Greeter {

    public void greet() {
        System.out.println("Hello");
    }

    public void greet(String name) {
        System.out.println("Hello, " + name);
    }
}
