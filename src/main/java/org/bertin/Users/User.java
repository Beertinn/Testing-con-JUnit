package org.bertin.Users;

import java.util.ArrayList;
import java.util.List;

public class User {

    private final int id;
    private static int contadorIds = 0;
    private String nombre;
    private int edad;

    public User(){
        this.id = ++contadorIds;
    }

    public User(String nombre, int edad){
        this();
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}';
    }


}
