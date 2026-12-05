// Crear una clase Temperature con el atributo privado Celsius.
// El método setCelsius() solo debe aceptar valore entre -100 y 100

package com.magodev.mouredev.encapsulation;

public class Temperature {

    private double celsius;

    public void setCelsius(double celsius) {
        if(celsius >= -100 && celsius <= 100) {
            this.celsius = celsius;
        } else {
            System.out.println("Temperatura fuera de rango");
        }

    }

    public double getCelsius() {
        return celsius;
    }
}
