package co.ciaf.HashShet;

import java.util.HashSet;
import java.util.Set;

public class DemoHashSet {

    public static void ejecutar() {
        Set<String> conjunto = new HashSet<>();
        conjunto.add("Colombia");
        conjunto.add("México");
        conjunto.add("Chile");
        conjunto.add("Colombia");


        System.out.println("HashSet (sin duplicados): " + conjunto);
        conjunto.remove("México");
        System.out.println("¿Contiene Chile? " + conjunto.contains("Chile"));
        System.out.println("Después de eliminar: " + conjunto);
        System.out.println();
    }


    public static void main(String[] args) {
        ejecutar();
    }
}
