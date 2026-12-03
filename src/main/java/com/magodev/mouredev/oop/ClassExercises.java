package com.magodev.mouredev.oop;

import java.util.ArrayList;

public class ClassExercises {
    public static void main(String[] args) {

        // Clase Book con atributos title y autor. Crear un objeto y muestra sus datos
        var book = new Book("El padrino", "Mario Puzzo");

        book.titulo = "El padrino";
        book.autor = "Mario Puzzo";

        System.out.println("Titulo: " + book.titulo);
        System.out.println("Autor: " + book.autor);

        // Clase Dog con método ladrar (bark)
        var dog = new Dog();

        dog.bark();

        // Class Car crea autos y muestra sus datos con el method showData()

        var auto1 = new Car("Audi", "A8");
        auto1.showData();

        // Clase Student con atributo score y método que muestra si aprobó

        var student1 = new Student(59);
        student1.verificarAprobacion();

        var student2 = new Student(65);
        student2.verificarAprobacion();

        // Clase BankAccount atributo balance, método deposito que suma el saldo

        var cuenta1 = new BankAccount(457);
        cuenta1.deposit(589);

        // Clase Rectangle con métodos para calcular el área y el perímetro
        var rectangulo = new Rectangle(6.0, 4.0);

        // Imprimimos
        System.out.println("Area del rectángulo: " + rectangulo.calculateArea());
        System.out.println("Perimetro del rectángulo: " + rectangulo.calculatePerimeter());

        // Clase worker que reciba nombre y salario y un método para mostrar su salario
        var worker1 = new Worker("Wilson Gonzalez", 1250);
        worker1.showSalary();

        var worker2 = new Worker("Beatriz Adriana", 1110);
        worker2.showSalary();

        var worker3 = new Worker("Bartolomeo Noguera", 2500);
        worker3.showSalary();

        // Varios objetos persona guardados en un ArrayList
        ArrayList<Persona> people = new ArrayList<>();

        var persona1 = new Persona("James Gosling", 71, "12345A");
        var persona2 = new Persona("Guido van Rossum", 70, "12345B");
        var persona3 = new Persona("Brendan Eich", 65, "12345C");

        people.add(persona1);
        people.add(persona2);
        people.add(persona3);

        for(var person : people) {
            person.diHola();
        }

        // Clase Product con metodo que aplica descuento
        var product1 = new Product("Monitor", 250);
        var product2 = new Product("Teclado mecánico", 45);

        product1.applyDiscount(20);
        product2.applyDiscount(10);



    }
}
