// Crear una clase Bird con el método fly(). Luego crear Eagle que sobre escriba fly()
// pero también llame al método original con super.fly

package com.magodev.mouredev.inheritance;

public class Eagle extends Bird {
    @Override
    public void fly() {
        super.fly();
        System.out.println("El aguila vuela alto y con precision");
    }
}
