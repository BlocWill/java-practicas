// Crear una clase abstracta Shape con un método calculateArea().
// Luego implementar ese método en Circle y Rectangle.

package com.magodev.mouredev.inheritance;

public class Circle extends Shape {

    private double radio;

    public Circle(double radio) {
        this.radio = radio;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radio * radio;
    }
}
