package co.ciaf.LinkedList;

import java.util.LinkedList;


public class DemoLinkedList {

    public static void ejecutar() {
        LinkedList<String> linked = new LinkedList<>();
        linked.add("Rojo");
        linked.add("Azul");
        linked.add("Verde");

        System.out.println("LinkedList: " + linked);
        linked.add(1, "Amarillo");
        System.out.println("Después de insertar: " + linked);
        linked.removeLast();
        System.out.println("Después de removeLast(): " + linked);
        System.out.println("Primer elemento: " + linked.getFirst());
        System.out.println();
    }

    public static void main(String[] args) {
        ejecutar();
    }
}
