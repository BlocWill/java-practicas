// Account tiene un saldo y métodos para deposit() y withdraw().
// SavingsAccount hereda y agrega un método addInterest()

package com.magodev.mouredev.inheritance;

public class Account {

    private double balance;

    public Account(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposito realizado: +" + amount + " | Saldo actual: " + balance);
        } else {
            System.out.println("El monto a depositar debe ser positivo");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Retiro realizado: -" + amount + " | Saldo actual: " + balance);
        } else {
            System.out.println("Fondos insuficiente o monto invalido");
        }
    }
}
