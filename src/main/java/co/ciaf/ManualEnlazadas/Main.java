package co.ciaf.ManualEnlazadas;

public class Main {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();

        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);

        System.out.println("¿Está 20 en la lista? " + lista.buscar(20));
        System.out.println("¿Está 99 en la lista? " + lista.buscar(99));
    }
}
