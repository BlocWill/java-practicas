// Crear una clase User con los atributos privados username  y password.
// Implementar los métodos setUsername(String username), setPassword(String password)
// y checkPassword(String inputPassword) que compare contraseñas.

package com.magodev.mouredev.encapsulation;

public class User {

    private String username;
    private String password;

    public void setUsername(String username){
        if(username != null && !username.isBlank()) {
            this.username = username;
        } else {
            System.out.println("El nombre de us usuario no puede estar vacio");
        }
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        if(password != null && password.length() >= 7) {
            this.password = password;
        } else {
            System.out.println("Error de password, por favor revisar!");
        }
    }

    public boolean checkPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }
}
