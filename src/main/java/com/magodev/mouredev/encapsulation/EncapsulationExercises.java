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

        //--------------------------------------------------------------------------------------------------

        var temperature = new Temperature();
        temperature.setCelsius(101);
        System.out.println(temperature.getCelsius());

        temperature.setCelsius(-101);
        System.out.println(temperature.getCelsius());

        temperature.setCelsius(38);
        System.out.println(temperature.getCelsius());

        temperature.setCelsius(-17.5);
        System.out.println(temperature.getCelsius());

        //-----------------------------------------------------------------------------------------------------

        var user = new User();
        user.setUsername("magodev");
        System.out.println(user.getUsername());
        user.setUsername(" ");
        System.out.println(user.getUsername());

        user.setPassword("clave2468");
        user.setPassword("1234");
        System.out.println(user.checkPassword("2468"));
        System.out.println(user.checkPassword("clave2468"));

        //------------------------------------------------------------------------------------------------------

        var employee = new Employee(1000);
        employee.raiseSalary(15);
        System.out.println(employee.getSalary());

        employee.raiseSalary(-5);
        System.out.println(employee.getSalary());

        //------------------------------------------------------------------------------------------------------

        var rectangle = new Rectangle();
        rectangle.setWidth(5);
        rectangle.setHeight(4);
        System.out.println(rectangle.calculateArea());

        rectangle.setWidth(0);
        rectangle.setHeight(-3);
        System.out.println(rectangle.calculateArea());

        //------------------------------------------------------------------------------------------------------

        var student = new Student();
        student.setGrade(59);
        System.out.println(student.isPassed());

        student.setGrade(60);
        System.out.println(student.isPassed());

        student.setGrade(89);
        System.out.println(student.isPassed());

        //-----------------------------------------------------------------------------------------------------

        var car = new Car();
        car.accelerate(50);
        System.out.println(car.getSpeed());
        car.accelerate(90);
        System.out.println(car.getSpeed());

        car.brake(40);
        System.out.println(car.getSpeed());
        car.brake(80);
        System.out.println(car.getSpeed());



    }
}
