package org.example;

import java.util.Collection;
import java.util.Map;

public class Estadistica implements Informes {

    private Map<Famoso, String> estadisticas;

    public Estadistica(Collection<Famoso> estadistica) {

    }

    @Override
    public void verPoliticos() {
        System.out.println(estadisticas.containsKey("Político"));
    }

    @Override
    public void informeJuzgado() {
        System.out.println("Listado ordenado por paises");
        String pais = String.valueOf(estadisticas.containsKey("Pais"));
        System.out.println();
    }

    @Override
    public void verRanking() {

    }
}
