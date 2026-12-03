package com.magodev.mouredev.oop;

public class Clases {
    public static void main(String[] args) {

        var persona = new Persona("Wilson", 45, "123456789A");


        persona.diHola();

        persona.nombre = "Magodev";

        System.out.println(persona.nombre);

       // persona.id = "123456789A";

        // Creación de otra persona
        var persona2 = new Persona("Nazareth", 7, "123456789B");
        persona2.diHola();
    }
}



