package com.magodev.mouredev.oop_test;

import com.magodev.mouredev.oop.Persona;

public class Clases {
    public static void main(String[] args) {

        var persona = new Persona("Wilson", -45, "123456789A");


        persona.diHola();

        System.out.println(persona.getId());

        persona.setEdad(45);
        System.out.println(persona.getEdad());

       // persona.nombre = "Magodev";

       // System.out.println(persona.nombre);

        // Creación de otra persona
       // var persona2 = new Persona("Nazareth", 7);
       // persona2.diHola();
    }
}



