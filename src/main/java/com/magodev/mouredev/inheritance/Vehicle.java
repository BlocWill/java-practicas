// Crear una clase Vehicle con un método move().
// Luego crear una subclase Car que herede de Vehicle y agregar el método honk()

package com.magodev.mouredev.inheritance;

public class Vehicle {
    public void move() {
        System.out.println("El vehiculo se esta moviendo");
    }

    public void describe() {
        System.out.println("Este es un vehiculo genérico");
    }
}
