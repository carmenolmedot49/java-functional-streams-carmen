package com.debuggeandoideas;
import java.util.Arrays;
import java.util.stream.Stream;

import com.debuggeandoideas.data.DBMusic;
import com.debuggeandoideas.dtos.Album;
import com.debuggeandoideas.dtos.Artist;
import com.debuggeandoideas.excerices.StreamExercises;




import com.debuggeandoideas.data.DBMusic;
import com.debuggeandoideas.excerices.StreamExercises;

import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {


        StreamExercises streamExercises = new StreamExercises();


        /* Ejemplo inicial

        Stream<Artist> stream = DBMusic.ARTISTS.stream()
                .peek(System.out::println)
                .toList();

        DBMusic.ARTISTS.stream()
                .forEach(System.out::println);

        */


        // EJERCICIO 2.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 2.1 — SENCILLO: Todos los artistas de Rock");
        streamExercises.getRockArtistNames().forEach(System.out::println);


        // EJERCICIO 2.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 2.2 — INTERMEDIO: Artistas que tienen más de 2 álbumes");
        streamExercises.getArtistsWithMultipleAlbums().forEach(System.out::println);


        // EJERCICIO 3.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 3.1 — SENCILLO: Los títulos de todos los álbumes");
        streamExercises.getAllAlbumTitles().forEach(System.out::println);


        // EJERCICIO 3.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 3.2 — INTERMEDIO: Todas las canciones de los artistas Pop");
        streamExercises.getAllSongsFromPopArtists().forEach(System.out::println);


        // EJERCICIO 4.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 4.1 — SENCILLO: Géneros musicales únicos");
        streamExercises.getUniqueGenresSorted().forEach(System.out::println);


        // EJERCICIO 4.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 4.2 — INTERMEDIO: Simulación de una paginación: página 2, tamaño de página 5");
        streamExercises.getArtistsPage2().forEach(System.out::println);

            // EXTRA: ¿Aparece tu artista favorito? Este espacio es para buscar por nombre a tu artista favorito en la base de datos DBMusic

        System.out.println(" ");
        System.out.println("EXTRA: ¿Aparece tu artista favorito?");
        streamExercises.artistaFavorito().forEach(System.out::println);


        // EJERCICIO 5.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 5.1 — SENCILLO: Artistas de E.E.U.U.");
        System.out.println(streamExercises.countUSAArtists());


        // EJERCICIO 5.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 5.2 — INTERMEDIO: La canción más larga");
        System.out.println(streamExercises.getLongestSong());

        System.out.println(" ");
        System.out.println("EJERCICIO 5.2 — INTERMEDIO: La canción más corta");
        System.out.println(streamExercises.getShortestSong());



        // EJERCICIO 6.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 6.1 — SENCILLO: ¿Todos los artistas Jazz son de E.E.U.U?");
        System.out.println(streamExercises.areAllJazzArtistsFromUSA());


        // EJERCICIO 6.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 6.2 — INTERMEDIO: Duración total de reproducción de todas las canciones");
        System.out.println(streamExercises.getTotalReproductions());


        // EJERCICIO 7.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 7.1 — SENCILLO: Países de los artistas que aparecen en la base de datos");
        streamExercises.getUniqueCountries().forEach(System.out::println);


        // EJERCICIO 7.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 7.2 — INTERMEDIO: Artistas de género Hip-Hop");
        Arrays.stream(streamExercises.getHipHopArtistsSortedDesc())
                .forEach(System.out::println);



        // EJERCICIO 8.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 8.1 — SENCILLO: Promedio de la duración de todas las canciones");
        System.out.println(streamExercises.getAverageSongDuration().getAsDouble());


        //EJERCICIO 8.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 8.2 — INTERMEDIO: Resumen estadístico de todas las canciones del género \"Pop\"");
        System.out.println(streamExercises.getPopReproductionStats());


        // EJERCICIO 9.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 9.1 — SENCILLO: Nombres de artistas que empiezan por una letra anterior a la M");
        streamExercises.getArtistsBeforeM().forEach(System.out::println);



        // EJERCICIO 9.2 — INTERMEDIO

        System.out.println(" ");
        System.out.println("EJERCICIO 9.2 — INTERMEDIO: Artistas con más de un álbum ordenados de menor a mayor.");
        streamExercises.getArtistsWithMoreThanOneAlbum().forEach(System.out::println);


        // EJERCICIO 10.1 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 10.1 — SENCILLO: Primer artista cuyo nombre contenga la palabra \"The\".");
        //System.out.println(streamExercises.getPopReproductionStats());


        // EJERCICIO 10.2 — SENCILLO

        System.out.println(" ");
        System.out.println("EJERCICIO 10.2 — SENCILLO: Cualquier artista del género \"Jazz\".");
        //System.out.println(streamExercises.getPopReproductionStats());

    }
}