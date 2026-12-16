// La clase Employee tiene los atributos name y salary.
// Manager hereda de Employee y agrega el atributo department

package com.magodev.mouredev.inheritance;

public class Employee {

    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void showInfo() {
        System.out.println("Empleado: " + name + " | Salario: " + salary);
    }
}
