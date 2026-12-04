// Crear una clase product con el atributo privado price.
// Añadir el método setPrice(double price) que solo permite precios mayores a 0

package com.magodev.mouredev.encapsulation;

public class Product {

    private double price;

    public void setPrice(double price) {
        if(price > 0) {
            this.price = price;
        } else {
            System.out.println("EL precio debe ser mayor a 0");
        }
    }

    public double getPrice() {
        return price;
    }
}
