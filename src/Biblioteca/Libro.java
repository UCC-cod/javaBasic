package Biblioteca;

import Composicion.Auto;

public class Libro {
    private String nombre;
    private Autor autor;

    public Libro(String nombre) {
        this.nombre = nombre;
    }

    public Libro(String nombre, Autor autor) {
        this.nombre = nombre;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "nombre='" + nombre + '\'' +
                ", autor=" + autor +
                '}';
    }
}
