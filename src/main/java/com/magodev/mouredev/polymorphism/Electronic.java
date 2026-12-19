// . Crea una clase Product con el método getPrice(). Luego, Book y Electronic deben sobrescribirlo
//  con su propia lógica de descuento. Recorre una lista de Product e imprime el precio final de cada uno.


package com.magodev.mouredev.polymorphism;

public class Electronic extends Product{

    public Electronic(String name, double basePrice) {
        super(name, basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrise() * 0.80;
    }
}
