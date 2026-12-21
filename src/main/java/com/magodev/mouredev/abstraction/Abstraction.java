package com.magodev.mouredev.abstraction;

public class Abstraction {
    public void main(String[] args) {

        var dog = new Dog();
        dog.sleep();
        dog.sound();

        var cat = new Cat();
        cat.sleep();
        cat.sound();

        var bird = new Bird();
        bird.fly();
        bird.sleep();
        bird.sound();

        var bat = new Bat();
        bat.fly();
        bat.sleep();
        bat.sound();

    }

    // clase abstracta
    public static abstract class Animal {

        public abstract void sound();

        public void sleep() {
            System.out.println("El animal esta durmiendo");
        }
    }

    public static class Dog extends Animal {
        @Override
        public void sound() {
            System.out.println("Guawwww Guawwwww");
        }

        @Override
        public void sleep() {
            System.out.println("Mi perro Bartolomeo esta durmiendo");
        }
    }

    public static class Cat extends Animal {

        @Override
        public void sound() {
            System.out.println("Miaw");
        }
    }


    // ********Interface*******//

    public interface flying {

        void fly();

    }

    public static class Bird extends Animal implements flying {

        @Override
        public void sound() {
            System.out.println("yiipp yiipp!");
        }

        @Override
        public void fly() {
            System.out.println("Soy un Condor volando muy alto");
        }
    }

    public static class Bat extends Animal implements flying {

        @Override
        public void sound() {
            System.out.println("Soy Batman");
        }

        @Override
        public void fly() {
            System.out.println("Estoy volando sobre ciudad Gótica");
        }
    }
}
