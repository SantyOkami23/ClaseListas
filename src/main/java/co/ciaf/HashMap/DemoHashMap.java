package co.ciaf.HashMap;

import java.util.HashMap;
import java.util.Map;

public class DemoHashMap {

    public static void ejecutar() {
        Map<String, Integer> mapa = new HashMap<>();
        mapa.put("Carlos", 25);
        mapa.put("Ana", 30);
        mapa.put("Luis", 20);

        System.out.println("HashMap: " + mapa);
        System.out.println("Edad de Ana: " + mapa.get("Ana"));
        mapa.remove("Luis");
        System.out.println("Contiene clave 'Luis'? " + mapa.containsKey("Luis"));
        System.out.println("Valores del mapa: " + mapa.values());
        System.out.println();
    }


    public static void main(String[] args) {
        ejecutar();
    }
}
