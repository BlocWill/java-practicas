//Crea una clase Character con método attack(). Luego crea subclases Warrior, Archer, Mage con
//ataques diferentes. En main, crea un array de Character y llama a attack() para cada uno.

package com.magodev.mouredev.polymorphism;

public class Warrior extends Character{

    @Override
    public void attack() {
        System.out.println("El Guerrero ataca con Mjölnir");
    }
}
