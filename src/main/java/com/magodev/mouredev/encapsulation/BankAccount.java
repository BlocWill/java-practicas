// Crear una clase BankAccount con el atributo privado balance.
// Implementar los métodos deposit(double amount) y withdraw(double amount) que validen las cantidades correctamente.

package com.magodev.mouredev.encapsulation;

public class BankAccount {

    private double balance;

    public void deposit(double amount) {
        if(amount > 0) {
            this.balance += amount;
        } else {
            System.out.println("Error al realizar esta operación");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= this.balance) {
            this.balance -= amount;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public double getBalance() {
        return balance;
    }
}
