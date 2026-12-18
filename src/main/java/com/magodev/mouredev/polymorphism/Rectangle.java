// Crear una clase Shape con el método calculateArea().
// Luego implementar subclases Circle y Rectangle con sus propias fórmulas
// usar una lista de Shape para recorrer e imprimir el área de varía figuras


package com.magodev.mouredev.polymorphism;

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
