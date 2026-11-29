// Crear una Clase Product y un metodo que aplique un descuento

package com.magodev.mouredev.oop;

public class Product {
    // Atributos
    String name;
    double price;

    // costructor
    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    // metodo que aplica descuento
    public void  applyDiscount(double discountPercentage) {
        this.price -= this.price * (discountPercentage / 100);
        System.out.println("Nuevo precio de: " + this.name +" :" + this.price);
    }

}
