package Biblioteca;

public class Biblioteca {
    private String nombre;
    private Libro libro;
    private Libro libro2;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        //Composición
        libro = new Libro("Cien Años de soledad");
        libro2 = new Libro("El amor en los tiempos del cólera");
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "nombre='" + nombre + '\'' +
                ", libro=" + libro +
                ", libro2=" + libro2 +
                '}';
    }
}
