package Herencia;

public class Diseñador extends Empleado{
    public Diseñador(String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
    }

    @Override
    public void trabajar() {
        System.out.println("Trabajando en diseño");
    }

    @Override
    public String toString() {
        return "Diseñador Gráfico{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                '}';
    }
}
