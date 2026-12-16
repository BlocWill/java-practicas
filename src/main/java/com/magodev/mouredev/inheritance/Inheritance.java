package com.magodev.mouredev.inheritance;

import org.w3c.dom.ls.LSOutput;

public class Inheritance {
    public static void main(String[] args) {
        // Herencia
        var animal = new Animal("Mi animal");
       // animal.name = "mi animal";
        animal.eat();

        var dog = new Dog("Bartolomeo", 8);
       // dog.name = "Bartolomeo";
        dog.eat();

        var cat = new Cat("Gato loco");
       // cat.name = "Gato loco";
        cat.eat();

        var bird = new Bird("Piolín");
       // bird.name = "Piolín";
        bird.eat();
        bird.fly();

    }

    public static class Animal {
        String name;

        public Animal(String name) {
            this.name = name;
        }

        public void eat() {
            System.out.println("El animal que se llama " + name + " esta comiendo");
        }
    }

    public static class Dog extends Animal {
        int age;

        public Dog(String name, int age) {
            super(name);
            this.age = age;
        }

        @Override
        public void eat() {
            System.out.println("El perro con nombre " + name + " esta comiendo");
        }
    }


    public static class Cat extends Animal {

        public Cat(String name) {
            super(name);
        }
    }

    public static class Bird extends Animal {

        public Bird(String name) {
            super(name);
        }

        public void fly() {
            System.out.println("Esta volando");
        }
    }
}

