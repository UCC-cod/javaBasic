package Herencia;

public class Gerente extends Empleado{
    public Gerente(String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
    }

    public void dirigir(){
        System.out.println("Dirigendo...");
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                '}';
    }
}
