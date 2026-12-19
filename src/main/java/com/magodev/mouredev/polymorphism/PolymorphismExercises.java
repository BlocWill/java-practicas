package com.magodev.mouredev.polymorphism;

import java.util.ArrayList;
import java.util.List;

public class PolymorphismExercises {
    public static void main(String[] args) {

        // Polimorfismo con lista de Animal
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Cow());

        for (Animal animal : animals) {
            animal.makeSound();
        }

        //_____________________________________________________________________________________________________
        //Lista de Shape
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0));
        shapes.add(new Rectangle(4.5, 2.5));
        shapes.add(new Circle(2.5));

        for (Shape shape : shapes) {
            System.out.println("Area: " + shape.calculateArea());
        }

        //-------------------------------------------------------------------------------------------------------
        //Sobrecarga de métodos en Printer
        Printer printer = new Printer();
        printer.print(9);
        printer.print("Hola java desde Printer");
        printer.print(4.5);

        //------------------------------------------------------------------------------------------------------
        //Sobrecarga de métodos en Greeter
        Greeter greeter = new Greeter();
        greeter.greet();
        greeter.greet("Naza");

        //-----------------------------------------------------------------------------------------------------
        //Polimorfismo con ArrayList<Vehicle>
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car());
        vehicles.add(new Bike());
        vehicles.add(new Truck());

        for (Vehicle vehicle : vehicles)
            vehicle.start();

        //------------------------------------------------------------------------------------------------------
        //Polimorfismo como parámetros de métodos
        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();

        sendNotification(email);
        sendNotification(sms);
        sendNotification(new Notification());

        //_________________________________________________________________________________________________________
        //Polimorfismo con getType() y showAnimalType()
        showAnimalType(new Cat());
        showAnimalType(new Dog());
        showAnimalType(new Horse());

        //-------------------------------------------------------------------------------------------------------
        //Sobrecarga de metodos con retorno en Converter
        Converter converter = new Converter();
        System.out.println(converter.convert(500));
        System.out.println(converter.convert(45.59));
        System.out.println(converter.convert("la gente es alérgica al cambio"));

        //-------------------------------------------------------------------------------------------------------
        //Polimorfismo con descuento en List<Product>
        List<Product> products = new ArrayList<>();
        products.add(new Book("El programador pracmatico", 93));
        products.add(new Electronic("Teclado mecánico", 45));
        products.add(new Product("Monopatín eléctrico", 450));

        for (Product product : products) {
            System.out.printf("%s -> Precio final: %.2f%n", product.getName(), product.getPrice());
        }

        //------------------------------------------------------------------------------------------------------
        //Polimorfismo con Array de Character
        Character[] characters = {
                new Warrior(),
                new Mage(),
                new Archer()
        };
        for(Character character : characters) {
            character.attack();
        }

    }
    private static void sendNotification(Notification n) {
        n.send();
    }

    private static void showAnimalType(Animal animal) {
        System.out.println("Tipo de animal: " + animal.getType());
    }





}
