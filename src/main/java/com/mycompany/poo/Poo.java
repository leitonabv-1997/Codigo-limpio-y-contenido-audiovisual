
package com.mycompany.poo;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Poo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1) Leer Excel");
            System.out.println("2) Crear Excel");
            System.out.println("0) Salir");
            System.out.print("Selecciona una opción: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": {
                    System.out.print("Ruta del Excel a leer: ");
                    String ruta = sc.nextLine().trim();
                    try {
                        List<Pelicula> peliculas = LeerExcel.leerExcelPeliculas(ruta);
                        for (Pelicula p : peliculas)
                            p.mostrarDetalles();
                    } catch (Exception e) {
                        System.err.println("Error al leer: " + e.getMessage() + e.getStackTrace());
                    }
                    System.out.print("Enter...");
                    sc.nextLine();
                    break;
                }
                case "2": {
                    System.out.print("Ruta destino del Excel a crear: ");
                    try {
                        List<Pelicula> peliculas = peliculasDemo();
                        LocalDateTime ahora = LocalDateTime.now();
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
                        String nombreArchivo = "mis_peliculas_" + ahora.format(formato) + ".xlsx";
                        GenerarExcel.generarExcelPeliculas(peliculas, nombreArchivo);
                        System.out.println("Excel creado exitosamente: " + nombreArchivo);
                    } catch (Exception e) {
                        System.err.println("Error al crear: " + e.getMessage());
                    }
                    System.out.print("Enter...");
                    sc.nextLine();
                    break;
                }
                case "0":
                    return;
                default:
            }
        }
    }

    private static List<Pelicula> peliculasDemo() {
        List<Pelicula> peliculas = new ArrayList<>();
        peliculas.add(new Pelicula("Black Panther", 134, "Acción", "Marvel Studios", "Chadwick Boseman", "Disney+",
                5400000, "Película"));
        peliculas.add(new Pelicula("The Matrix", 136, "Ciencia Ficción", "Warner Bros", "Keanu Reeves", "HBO Max",
                3200000, "Película"));
        peliculas.add(new Pelicula("Gladiator", 155, "Acción", "DreamWorks", "Russell Crowe", "Netflix", 2800000,
                "Película"));
        peliculas.add(new Pelicula("John Wick 3", 130, "Acción", "Lionsgate", "Keanu Reeves", "Prime Video", 4100000,
                "Parte 3"));
        peliculas.add(new Pelicula("Shrek 2", 93, "Animación", "DreamWorks", "Mike Myers (voz)", "Netflix", 3500000,
                "Película"));
        peliculas.add(
                new Pelicula("Coco", 105, "Animación", "Pixar", "Anthony Gonzalez", "Disney+", 5000000, "Película"));
        peliculas.add(new Pelicula("Dune", 155, "Ciencia Ficción", "Legendary Pictures", "Timothée Chalamet", "HBO Max",
                4600000, "Parte 1"));
        peliculas.add(new Pelicula("Spider-Man: No Way Home", 148, "Superhéroes", "Sony / Marvel", "Tom Holland",
                "Disney+", 7800000, "Película"));
        peliculas.add(new Pelicula("Mad Max: Fury Road", 120, "Acción", "Warner Bros", "Tom Hardy", "Netflix", 2900000,
                "Película"));
        peliculas.add(new Pelicula("The Lion King (2019)", 118, "Animación", "Disney", "Donald Glover", "Disney+",
                4200000, "Película"));
        return peliculas;
    }
}
