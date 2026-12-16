// La clase Employee tiene los atributos name y salary.
// Manager hereda de Employee y agrega el atributo department

package com.magodev.mouredev.inheritance;

public class Manager extends Employee {

    private String department;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public void showInfo() {
        System.out.println("Manager: " + name + " | Salario: " + salary + " | Departamento: " + department);
    }
}
