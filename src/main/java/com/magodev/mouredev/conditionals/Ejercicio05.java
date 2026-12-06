// 5- Verificar si un numero esta en el rango del 1 a 100

package com.magodev.mouredev.conditionals;

public class Ejercicio05 {
    public static void main(String[] args) {

        var valor = 0;

        if (valor >= 1 && valor <=100) {
            System.out.println("El numero esta en el rango del 1 al 100");
        } else {
            System.out.println("El numero esta fuera del rango del 1 al 100");
        }
    }
}
