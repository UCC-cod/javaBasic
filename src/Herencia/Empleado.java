package Herencia;

public class Empleado {
    protected String nombre;
    protected String apellido;
    protected int edad;

    public Empleado(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public void trabajar(){
        System.out.println("Trabajando...");
    }
}
