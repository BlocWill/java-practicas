// Crear una clase Book con el atributo privado title.
// Permite leerlo con el método getTitle() pero no modificarlo sin setTitle()
// el título debe asignarse solo por el constructor.

package com.magodev.mouredev.encapsulation;

public class Book {

    final private String title;

    public  Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
