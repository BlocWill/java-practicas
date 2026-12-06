// Crear una clase Car con el atributo privado speed.
// Agregar los métodos accelerate(int amount) que aumente la velocidad (maxima 120)
// y brake(int amount) que reduzca(mínimo 0)

package com.magodev.mouredev.encapsulation;

public class Car {

    private int speed;

    // getter para consultar la velocidad actual
    public int getSpeed() {
        return speed;
    }

    public void accelerate(int amount) {
        if (amount > 0) {
            if (this.speed + amount > 120) {
                this.speed =120;
                System.out.println("velocidad maxima alcanzada (120)");
            } else {
                this.speed += amount;
            }
        } else {
            System.out.println("El incremento debe ser mayor a 0");
        }
    }

    public void brake(int amount) {
        if (amount > 0) {
            if(this.speed - amount < 0) {
                this.speed = 0;
                System.out.println("El vehiculo de a detenido (0)");
            } else {
                this.speed -= amount;
            }
        } else {
            System.out.println("La reduccion debe ser mayor a 0");
        }
    }
}
