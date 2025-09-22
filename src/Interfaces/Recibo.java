package Interfaces;

public class Recibo implements Imprimible, Limpiar {
    @Override
    public void imprimir() {
        System.out.println("Estoy imprimiendo un recibo");
    }

    @Override
    public void eliminar() {
        System.out.println("Estoy eliminando un recibo");
    }

    public void verRecibo(){
        System.out.println("Estoy verificando un recibo");
    }
}
