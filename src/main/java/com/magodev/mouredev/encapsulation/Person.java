// Crear una clase Person con atributos privados name y age.
// Usar los métodos getName(), setName() getAge() setAge() para asignar y mostrar valores desde otra clase.

package com.magodev.mouredev.encapsulation;

public class Person {

    private String name;
    private int age;


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
