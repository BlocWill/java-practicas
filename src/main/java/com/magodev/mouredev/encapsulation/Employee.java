// Crear una clase Employee con el atributo privado salary.
// Agregar el método raiseSalary(double percent) que solo permita aumentos positivos.

package com.magodev.mouredev.encapsulation;

public class Employee {

    private double salary;

    public double getSalary() {
        return salary;
    }

    public Employee(double salary) {
        if(salary > 0) {
            this.salary = salary;
        }
    }

    public void raiseSalary(double percent) {
        if(percent > 0) {
            this.salary += this.salary * (percent/100);
        } else {
            System.out.println("El porcentaje de aumento debe ser mayor a 0");
        }
    }
}
