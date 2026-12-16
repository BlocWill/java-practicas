// Crear una clase abstracta Shape con un método
// calculateArea(). Luego implementar ese método en Circle y Rectangle.

package com.magodev.mouredev.inheritance;

public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}
