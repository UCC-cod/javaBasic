package Herencia;

public class Desarrollador extends Empleado{
    public Desarrollador(String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
    }

    public void codificando(){
        System.out.println("Codificando");
    }

    @Override
    public String toString() {
        return "Desarrollador{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                '}';
    }
}
