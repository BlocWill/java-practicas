// Crear una clase Notification con método send(), y subclase EmailNotification, SMSNotification.
// Luego crear una función sendNotification(notification n) que reciba cualquier tipo y lo ejecute.

package com.magodev.mouredev.polymorphism;

public class EmailNotification extends Notification {

    @Override
    public void send() {
        System.out.println("Enviando notificación por correo electrónico");
    }
}
