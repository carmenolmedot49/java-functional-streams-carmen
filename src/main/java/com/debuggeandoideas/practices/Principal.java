package com.debuggeandoideas.practices;


public class Principal {

    public static void main(String[] args) {

        StreamPractice streamExercises = new StreamPractice();

        // EJERCICIO 1 — FÁCIL

        System.out.println("EJERCICIO 1 — FÁCIL: Nombres de todos los artistas ordenados por cantidad de álbumes de mayor a menor");
        streamExercises.getArtistsSortedByAlbumCountDesc().forEach(System.out::println);


        // EJERCICIO 2 — FÁCIL

        System.out.println(" ");
        System.out.println("EJERCICIO 2 — FÁCIL: ¿Existe algún artista de Francia?");
        System.out.println(streamExercises.hasArtistFromFrance());


        // EJERCICIO 3 — FÁCIL

        System.out.println(" ");
        System.out.println("EJERCICIO 3 — FÁCIL: Nombre del artista con el nombre más largo");
        System.out.println(streamExercises.getLongestArtistName());


        // EJERCICIO 4 — FÁCIL

        System.out.println(" ");
        System.out.println("EJERCICIO 4 — FÁCIL: Títulos de álbumes lanzados después del año 2000 (sin duplicados)");
        streamExercises.getAlbumTitlesAfter2000().forEach(System.out::println);


        // EJERCICIO 5 — FÁCIL

        System.out.println(" ");
        System.out.println("EJERCICIO 5 — FÁCIL: Canción con más reproducciones de todo el catálogo");
        System.out.println(streamExercises.getMostReproducedSong());


        // EJERCICIO 6 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 6 — INTERMEDIO: ¿Ningún artista de Jazz es de fuera de USA?");
        System.out.println(streamExercises.noJazzArtistOutsideUSA());


        // EJERCICIO 7 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 7 — INTERMEDIO: Canciones de más de 5 minutos (ordenadas de mayor a menor duración)");
        streamExercises.getSongsLongerThan5Minutes().forEach(System.out::println);


        // EJERCICIO 8 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 8 — INTERMEDIO: Promedio de reproducciones de las canciones de Rock");
        System.out.println(streamExercises.getAverageReproductionsRock());


        // EJERCICIO 9 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 9 — INTERMEDIO: Total de canciones de artistas del género Latin");
        System.out.println(streamExercises.getTotalLatinSongs());


        // EJERCICIO 10 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 10 — INTERMEDIO: Total de reproducciones del catálogo (stream en paralelo)");
        System.out.println(streamExercises.getTotalReproductionsParallel());

    }
}
