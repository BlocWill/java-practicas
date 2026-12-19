// . Crea una clase Product con el método getPrice(). Luego, Book y Electronic deben sobrescribirlo
//  con su propia lógica de descuento. Recorre una lista de Product e imprime el precio final de cada uno.

package com.magodev.mouredev.polymorphism;

public class Product {

    private final String name;
    private final double basePrise;

    public Product(String name, double basePrice) {
        this.name = name;
        this.basePrise = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrise() {
        return basePrise;
    }

    public double getPrice() {
        return basePrise;
    }
}
