// Crear una clase Printer con varios métodos print()
// sobrecargados que acepten diferentes tipos de parámetros (String, int, double)
// llamar a cada uno desde main.

package com.magodev.mouredev.polymorphism;

public class Printer {

    public void print(String text) {
        System.out.println("Texto: " + text);
    }

    public void print(int number) {
        System.out.println("Entero: " + number);
    }

    public void print(double decimal) {
        System.out.println("Decimal: " + decimal);
    }
}
