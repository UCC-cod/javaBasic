import Agregacion.Curso;
import Agregacion.Profesor;
import Biblioteca.Biblioteca;
import ClasesAbstractas.Circulo;
import ClasesAbstractas.Rectangulo;
import ClasesAbstractas.Triangulo;
import Composicion.Auto;
import Excepciones.Login;
import Excepciones.UsuarioNoEncontrado;
import Herencia.Diseñador;
import Herencia.Gerente;
import Interfaces.Factura;
import Interfaces.Recibo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Auto auto = new Auto();
        //System.out.println(auto);

        Profesor profesor = new Profesor("Adriana");
        Curso curso = new Curso("Programación", profesor);
        //System.out.println(curso);

        Biblioteca biblioteca = new Biblioteca("Biblioteca");
        //System.out.println("Biblioteca: " + biblioteca);

        Gerente gerente = new Gerente("Juan", "Machado", 24);
        //System.out.println(gerente);
        //gerente.dirigir();

        Diseñador diseñador = new Diseñador("Juan", "Machado", 24);
        //System.out.println(diseñador);
        //diseñador.trabajar();


        Rectangulo  rectangulo = new Rectangulo(24, 24);
        //System.out.println(rectangulo.calcularArea());

        Triangulo triangulo = new Triangulo(24, 24);
        //System.out.println(triangulo.calcularArea());

        Circulo circulo = new Circulo(24);
        //System.out.println(circulo.calcularArea());

        Recibo recibo = new Recibo();
        //recibo.imprimir();
        //recibo.eliminar();

        Factura factura = new Factura();
        //factura.imprimir();


        //Estructuras de datos
        //ArrayList

        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Adriana");
        nombres.add("Andrés");
        nombres.add("Emma");
        //System.out.println("Nombres: " + nombres);

        Set<String> dni = new HashSet<>();
        dni.add("123");
        dni.add("456");
        dni.add("123");
        //System.out.println("DNI: " + dni);

        HashMap<String, Integer> notas = new HashMap<>();
        notas.put("Adriana", 3);
        notas.put("Emma", 5);
        //System.out.println("Notas: " + notas);


        /*Excepciones
        try {
            double resultado = Math.sqrt(-1);
        } catch (Exception e) {
            //System.out.println("No se pudo realizar la operacion" + e.getMessage());
        } finally {
            //System.out.println("Este bloque siempre se ejecuta");
        }*/

        Login login = new Login();
        try{
            login.login("usuario1", "123");
        }catch (UsuarioNoEncontrado ex){
            System.out.println("Usuario no encontrado");
        }finally {
            System.out.println("Esto siempre se ejecuta");
        }
    }
}