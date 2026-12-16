package com.magodev.mouredev.inheritance;

public class InheritanceExercises {
    public static void main(String[] args) {

        // Creación de un nuevo Car (corsa)
        var corsa = new Car();

        corsa.move();
        corsa.honk();

        //---------------------------------------------------------------------------------------------------
        //Creación de un nuevo student
        var student = new Student("mago", 45, "java");
        student.study();

        //---------------------------------------------------------------------------------------------------
        // Creación de un nuevo Dog y Cat
        var dog = new Dog();
        var cat = new Cat();

        dog.makeSound();
        cat.makeSound();

        //----------------------------------------------------------------------------------------------------
        // Creación de un nuevo Employee y Manager
        var employee = new Employee("Adriana", 500);
        var manager = new Manager("Nazareth", 1000, "Juegos");

        employee.showInfo();
        manager.showInfo();
    }
}
