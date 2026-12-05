package com.magodev.mouredev.encapsulation;

public class EncapsulationExercises {
    public static void main(String[] args) {

        var person = new Person();
        person.setName("Linus");
        person.setAge(56);
        System.out.println("Persona: " + person.getName() + ", edad: " + person.getAge());

        //----------------------------------------------------------------------------------------------

        var product = new Product();
        product.setPrice(-78);
        System.out.println(product.getPrice());

        product.setPrice(739);
        System.out.println(product.getPrice());

        //------------------------------------------------------------------------------------------------

        var account = new BankAccount();
        account.deposit(500);
        System.out.println(account.getBalance());

        account.withdraw(800);
        System.out.println(account.getBalance());

        account.withdraw(182);
        System.out.println(account.getBalance());

        account.withdraw(-500);
        System.out.println(account.getBalance());

        //--------------------------------------------------------------------------------------------------

        var book = new Book("El arte de la programación");
        System.out.println(book.getTitle());




    }
}
