// Crear una clase Rectangle con los atributos privados width y height.
// Agregar setters y el método calculateArea() que devuelva el resultado de width * height.

package com.magodev.mouredev.encapsulation;

public class Rectangle {

    private double width;
    private double height;

    // setters con validación
    public void setWidth(double width) {
        if(width > 0) {
            this.width = width;
        } else {
            System.out.println("width debe ser mayor a 0");
        }
    }
    public void setHeight(double height) {
        if(height > 0) {
            this.height = height;
        } else {
            System.out.println("height debe ser mayor a 0");
        }
    }

    // getters para verificar
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }

    public double calculateArea() {
        return this.width * this.height;
    }

}
