// Definir una clase Person con los atributos name y age.
// Luego crear una clase Student que agregue el atributo grade y un método study()

package com.magodev.mouredev.inheritance;

public class Person {

   protected String name;
   protected int age;

   public Person(String name, int age) {
       this.name = name;
       this.age = age;
   }

   public String getName() {
       return name;
   }

    public int getAge() {
        return age;
    }
}
