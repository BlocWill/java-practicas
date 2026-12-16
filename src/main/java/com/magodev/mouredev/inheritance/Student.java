// Definir una clase Person con los atributos name y age.
// Luego crear una clase Student que agregue el atributo grade y un método study()

package com.magodev.mouredev.inheritance;

public class Student extends Person {

   private String grade;

    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;

    }

    public String getGrade() {
        return grade;
    }

    public void study() {
        System.out.println(name + " (" + age + " años) esta estudiando en " + grade);
    }
}
