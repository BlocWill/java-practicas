// Crear una clase Vehicle con un método move().
// Luego crear una subclase Car que herede de Vehicle y agregar el método honk()

package com.magodev.mouredev.inheritance;

// Creación de subclase

public class Car extends Vehicle {

    public void honk() {
        System.out.println("beep beep!");
    }

    @Override
    public void describe() {
        System.out.println("Soy un Subaru ideal para carreteras en mal estado");
    }
}
