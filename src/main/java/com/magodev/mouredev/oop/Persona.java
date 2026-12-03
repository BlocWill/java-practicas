package com.magodev.mouredev.oop;

public class Persona {

    // Atributos

    protected String nombre;
    private int edad;
    final private String id;

    // Constructor: este recibe el nombre de la Clase, podemos decidir que parametros recibe el constructor

    public Persona(String nombre, int edad, String id) {

        this.nombre = nombre;
        this.setEdad(edad);
        this.id = id;
    }

    // Métodos

    public void diHola() {
        System.out.println("Hola mi nombre es: " + nombre + " " + "y tengo: " + edad + " " + "años " + "y mi id es: " + id);
    }

    // getter aquí tenemos la posibilidad de acceder al ID sin modificarlo

    public int getEdad() {
        return edad;
    }

    public String getId() {
        return id;
    }

    // setter esta función me permite establecer datos
    public void setEdad(int edad){
        if(edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad no valida");
        }

    }
}
