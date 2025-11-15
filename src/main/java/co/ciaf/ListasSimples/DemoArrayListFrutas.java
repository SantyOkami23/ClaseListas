package co.ciaf.ListasSimples;

import java.util.ArrayList;

public class DemoArrayListFrutas {

    public static void main(String[] args) {


        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Banano");
        frutas.add("Pera");

        System.out.println("Lista inicial: " + frutas);


        frutas.add("Uva");
        frutas.add(1, "Mango"); // Insertar en posición específica
        System.out.println("Después de insertar Uva y Mango: " + frutas);


        System.out.println("¿Contiene 'Pera'? " + frutas.contains("Pera"));
        System.out.println("Índice de 'Banano': " + frutas.indexOf("Banano"));


        frutas.set(0, "Manzana Verde");
        System.out.println("Después de actualizar primer elemento: " + frutas);


        frutas.remove("Mango"); // eliminar por valor
        frutas.remove(1);       // eliminar por índice
        System.out.println("Después de eliminar Mango y el elemento en índice 1: " + frutas);


        System.out.println("Recorriendo lista:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}
