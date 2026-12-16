package com.magodev.mouredev.inheritance;

public class InheritanceExercises {
    public static void main(String[] args) {

        // creación de un nuevo Car (corsa)
        var corsa = new Car();

        corsa.move();
        corsa.honk();

        //---------------------------------------------------------------------------------------------------
        //creación de un nuevo student
        var student = new Student("mago", 45, "java");
        student.study();

        //---------------------------------------------------------------------------------------------------

    }
}
