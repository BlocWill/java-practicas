// Crear una clase Converter con métodos convert(int), convert(double), convert(String)
// que devuelvan varios formatos de texto.

package com.magodev.mouredev.polymorphism;

import java.util.Locale;

public class Converter {

    public String convert(int value) {
        return "Numero entero: " + value;
    }

    public String convert(double value) {
        return String.format("numero decimal: %.2f" , value);
    }

    public String convert(String text) {
        return ("Texto en mayúscula: " + text.toUpperCase());
    }
}
