// Crear una clase Vehicle con un método start().
// Luego crear Car, Bike y Truck que sobrescriban ese método.
// Recorre una lista ArrayList<Vehicle> para llamar a start() en cada uno.


package com.magodev.mouredev.polymorphism;

public class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("El Subaru se esta encendiendo por la llave o botón");
    }
}
