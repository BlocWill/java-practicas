// Aquí guardamos la tasa de interés (por ejemplo interestRate en porcentaje, como 5.0 para 5%)
// y en addInterest() calculamos el interés sobre getBalance() y lo sumamos usando deposit(interest)

package com.magodev.mouredev.inheritance;

public class SavingsAccount extends Account {

    private double interesRate;

    public SavingsAccount(double initialBalance, double interesRate) {
        super(initialBalance);
        this.interesRate = interesRate;
    }

    public void addInterest() {
        double interest = getBalance() * (interesRate / 100);
        System.out.println("Aplicando interés (" + interesRate + "%): +" + interest);
        deposit(interest);
    }
}
