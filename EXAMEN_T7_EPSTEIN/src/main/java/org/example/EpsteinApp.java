package org.example;

import org.example.EntradaDatos;
import org.example.Famoso;

import java.util.Collection;
import java.util.Scanner;

public class EpsteinApp {

    private static Collection<Famoso> listaEpstein;
    static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("Procesando datos desde EntradaDatos...");
        EntradaDatos.generarDatos();
        System.out.println("--Grabando famoso" + EntradaDatos.getDatosActuales());
        System.out.println("Procesado de datos finalizado");

        nuevoFamoso();

        buscarFamoso();

        eliminarMenores();

        generarEstadisticas();
    }

    public static void procesarDatos() {
        System.out.println("Procesando datos desde EntradaDatos...");
        EntradaDatos.generarDatos();
        System.out.println("--Grabando famoso" + EntradaDatos.getDatosActuales());
        System.out.println("Procesado de datos finalizado");

    }

    public static void nuevoFamoso() {
        System.out.println("Insertando famoso...");
        System.out.println("Nombre:");
        String nombre = teclado.nextLine();
        System.out.println("País");
        String pais = teclado.nextLine();
        System.out.println("Profesión");
        String profesion = teclado.nextLine();
        System.out.println("Edad:");
        int edad = teclado.nextInt();

        EntradaDatos.datos.offer(new Famoso(nombre, pais, profesion, edad));
        System.out.println("Famoso insertado");
    }

    public static void buscarFamoso() {
        System.out.println("Introduce la persona a buscar...");
        String persona = teclado.nextLine();

        if (listaEpstein.contains(persona)) {
            System.out.println("La persona está en la lista");
        } else {
            System.out.println("La persona no está en la lista");
        }
    }

    public static void eliminarMenores() {

    }

    public static boolean generarEstadisticas() {

        return true;

    }
}
