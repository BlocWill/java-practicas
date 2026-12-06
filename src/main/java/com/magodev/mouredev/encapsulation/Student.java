// Crear una clase Student con el atributo privado grade.
// Agregar los métodos setGrade(int grade) y isPassed() que retorne true si la nota es mayor o igual a 60.

package com.magodev.mouredev.encapsulation;

public class Student {

    private int grade;

    public void setGrade(int grade) {
        if(grade >= 60 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println("Fuera de rango");
        }
    }

    public int getGrade() {
        return grade;
    }

    public boolean isPassed() {
        return this.grade >= 60;
    }
}
