package com.magodev.mouredev.polymorphism;

import org.w3c.dom.ls.LSOutput;

public class Polymorphism {
    public static void main(String[] args) {

        // polimorfismo
        // permite que distintos objetos respondan de manera diferente al mismo método

        // -Polimorfismo por herencia (sobrescritura)

        var animal = new Animal();
        animal.sound();

        var dog = new Dog();
        dog.sound();

        // -Polimorfismopor sobrecarga (sobrecarga de métodos) definir varios métodos con el mismo nombre y
        // parámetros diferentes

        var calculator = new Calculator();
        System.out.println(calculator.sum(3, 8));
        System.out.println(calculator.sum(4.5, 7.0));
        System.out.println(calculator.sum(5, 5, 10));

    }
        // -Polimorfismo por herencia (sobrescritura)

    public static class Animal {

        public void sound() {
            System.out.println("Algún sonido");
        }
    }

    public static class Dog extends Animal {

        @Override
        public void sound() {
            System.out.println("Guau Guau");
        }
    }

       // -Polimorfismopor sobrecarga (sobrecarga de métodos)

    public static class Calculator {

        public int sum(int a, int b) {
            return a + b;
        }

        public double sum(double a, double b) {
            return a + b;
        }

        public int sum(int a, int b, int c) {
            return a + b + c;
        }
    }
}
