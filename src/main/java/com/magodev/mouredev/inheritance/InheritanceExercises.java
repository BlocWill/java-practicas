package com.magodev.mouredev.inheritance;

import java.util.ArrayList;
import java.util.List;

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

        //-----------------------------------------------------------------------------------------------------
        // Creación de un nuevo Circle y Rectangle (clase abstracta)
        Shape circle = new Circle(6.0);
        Shape rectangle = new Rectangle(4.0, 6.0);

        System.out.println("El area del circulo es: " + circle.calculateArea());
        System.out.println("El area del rectángulo es: " + rectangle.calculateArea());

        //----------------------------------------------------------------------------------------------------
        // Creación de un nuevo Eagle
        var eagle = new Eagle();
        eagle.fly();

        //----------------------------------------------------------------------------------------------------
        // Creación de un nuevo Phone
        var phone = new Phone();

        //---------------------------------------------------------------------------------------------------
        // Creación de un nuevo SavingsAccount
        var savingsAccount = new SavingsAccount(2000, 10);
        savingsAccount.deposit(800);
        savingsAccount.withdraw(200);
        savingsAccount.addInterest();
        System.out.println("Saldo final en cuenta de ahorros: " + savingsAccount.getBalance());

        //--------------------------------------------------------------------------------------------------
        // Creación de distintos vehículos con describe() sobrescrito
        Vehicle carVehicle = new Car();
        Vehicle bikeVehicle = new Bike();
        Vehicle truckVehicle = new Truck();

        carVehicle.describe();
        bikeVehicle.describe();
        truckVehicle.describe();

        //--------------------------------------------------------------------------------------------------
        // Creación de ArrayList<animal> con Dog, Car y Bird.
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Bird());

        for(Animal animal: animals) {
            animal.makeSound();
        }
    }
}
