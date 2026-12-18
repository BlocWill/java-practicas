// Crear una clase Shape con el método calculateArea().
// Luego implementar subclases Circle y Rectangle con sus propias fórmulas
// usar una lista de Shape para recorrer e imprimir el área de varía figuras


package com.magodev.mouredev.polymorphism;

public class Circle extends Shape{

    private double radio;

    public Circle(double radio) {
        this.radio = radio;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radio * radio;
    }
}
