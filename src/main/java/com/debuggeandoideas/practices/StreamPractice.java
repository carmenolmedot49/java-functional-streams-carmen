package com.debuggeandoideas.practices;

import com.debuggeandoideas.data.DBMusic;
import com.debuggeandoideas.dtos.Album;
import com.debuggeandoideas.dtos.Artist;
import com.debuggeandoideas.dtos.Song;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class StreamPractice {

    // ════════════════════════════════════════════════════════════════
    // EJERCICIOS DE PRÁCTICA — Stream API
    // ════════════════════════════════════════════════════════════════

    /**
     * EJERCICIO 1 — FÁCIL
     * <p>
     * Retorna una lista con los nombres de todos los artistas
     * ordenados por la cantidad de álbumes de MAYOR a MENOR.
     * <p>
     * Operadores: sorted + map + toList
     * <p>
     * Ejemplo de salida esperada:
     *   ["The Beatles", "Pink Floyd", "Led Zeppelin", ...]
     * <p>
     * @return List<String> nombres ordenados por cantidad de álbumes descendente
     */
    public List<String> getArtistsSortedByAlbumCountDesc() {
        return DBMusic.ARTISTS.stream()
                .sorted(Comparator.comparingInt(artist -> -artist.getAlbums().size()))
                .map(Artist::getName)
                .toList();

    }


    /**
     * EJERCICIO 2 — FÁCIL
     * <p>
     * Retorna true si existe AL MENOS UN artista de Francia.
     * <p>
     * Operadores: anyMatch
     * <p>
     * Ejemplo de salida esperada:
     *   true
     * <p>
     * @return boolean — true si hay algún artista de Francia
     */
    public boolean hasArtistFromFrance() {
        return DBMusic.ARTISTS.stream()
                .anyMatch(artist -> artist.getCountry().equalsIgnoreCase("France"));
    }

    /**
     * EJERCICIO 3 — FÁCIL
     * <p>
     * Retorna el nombre del artista con el nombre más largo.
     * <p>
     * Operadores: map + max
     * <p>
     * Ejemplo de salida esperada:
     *   Optional["Red Hot Chili Peppers"]
     * <p>
     * @return Optional<String> con el nombre más largo
     */
    public Optional<String> getLongestArtistName() {
        return DBMusic.ARTISTS.stream()
                .map(Artist::getName)
                .max(Comparator.comparingInt(String::length));
    }

    /**
     * EJERCICIO 4 — FÁCIL
     * <p>
     * Retorna una lista con los títulos de todos los álbumes
     * lanzados después del año 2000, sin duplicados.
     * <p>
     * Operadores: flatMap + filter + map + distinct + toList
     * <p>
     * @return List<String> títulos de álbumes post-2000 sin duplicados
     */
    public List<String> getAlbumTitlesAfter2000() {
        return DBMusic.ARTISTS.stream()
                .flatMap(artist -> artist.getAlbums().stream())
                .filter(album -> album.getYear() > 2000)
                .map(Album::getTitle)
                .distinct()
                .toList();
    }

    /**
     * EJERCICIO 5 — FÁCIL
     * <p>
     * Retorna la canción con más reproducciones de TODO el catálogo.
     * <p>
     * Operadores: flatMap + flatMap + max
     * <p>
     * Ejemplo de salida esperada:
     *   Optional[Song{title="Blinding Lights"}]
     * <p>
     * @return Optional<Song> con la canción más reproducida
     */
    public Optional<Song> getMostReproducedSong() {
        return DBMusic.ARTISTS.stream()
                .flatMap(artist -> artist.getAlbums().stream())
                .flatMap(album -> album.getSongs().stream())
                .max(Comparator.comparingInt(Song::getReproductions));
    }

    /**
     * EJERCICIO 6 — INTERMEDIO
     * <p>
     * Retorna true si NINGÚN artista del género "Jazz"
     * es de un país fuera de USA.
     * <p>
     * Operadores: filter + noneMatch
     * <p>
     * Ejemplo de salida esperada:
     *   true
     * <p>
     * @return boolean — true si todos los artistas de Jazz son de USA
     */
    public boolean noJazzArtistOutsideUSA() {
        return DBMusic.ARTISTS.stream()
                .filter(artist -> artist.getGenre().equalsIgnoreCase("Jazz"))
                .noneMatch(artist -> !artist.getCountry().equalsIgnoreCase("USA"));
    }

    /**
     * EJERCICIO 7 — INTERMEDIO
     * <p>
     * Retorna una lista con los títulos de las canciones
     * que duren MÁS de 5 minutos (300 segundos),
     * ordenadas por duración de MAYOR a MENOR.
     * <p>
     * Operadores: flatMap + flatMap + filter + sorted + map + toList
     * <p>
     * @return List<String> títulos de canciones de más de 5 minutos
     */
    public List<String> getSongsLongerThan5Minutes() {
        return DBMusic.ARTISTS.stream()
                .flatMap(artist -> artist.getAlbums().stream())
                .flatMap(album -> album.getSongs().stream())
                .filter(song -> song.getDurationSeconds() > 300)
                .sorted(Comparator.comparingInt(Song::getDurationSeconds).reversed())
                .map(Song::getTitle)
                .toList();
    }

    /**
     * EJERCICIO 8 — INTERMEDIO
     * <p>
     * Calcula el promedio de reproducciones de todas las canciones
     * del género "Rock".
     * <p>
     * Operadores: filter + flatMap + flatMap + mapToLong + average
     * <p>
     * Ejemplo de salida esperada:
     *   OptionalDouble[754_320_000.0]
     * <p>
     * @return OptionalDouble con el promedio de reproducciones del género Rock
     */
    public OptionalDouble getAverageReproductionsRock() {
        return DBMusic.ARTISTS.stream()
                .filter(artist -> artist.getGenre().equalsIgnoreCase("Rock"))
                .flatMap(artist -> artist.getAlbums().stream())
                .flatMap(album -> album.getSongs().stream())
                .mapToLong(Song::getReproductions)
                .average();
    }

    /**
     * EJERCICIO 9 — INTERMEDIO
     * <p>
     * Retorna el total de canciones de TODOS los artistas
     * de Latinoamérica (género "Latin") usando reduce.
     * <p>
     * Operadores: filter + flatMap + flatMap + mapToLong + reduce
     * <p>
     * Ejemplo de salida esperada:
     *   34
     * <p>
     * @return long con el total de canciones del género Latin
     */
    public long getTotalLatinSongs() {
        return DBMusic.ARTISTS.stream()
                .filter(artist -> artist.getGenre().equalsIgnoreCase("Latin"))
                .flatMap(artist -> artist.getAlbums().stream())
                .flatMap(album -> album.getSongs().stream())
                .mapToLong(song -> 1L)
                .reduce(0L, Long::sum);
    }

    /**
     * EJERCICIO 10 — INTERMEDIO
     * <p>
     * Calcula el TOTAL de reproducciones de todas las canciones
     * del catálogo completo procesando el stream en PARALELO.
     * <p>
     * Nota: este ejercicio simula un dataset enorme donde
     * el procesamiento paralelo tiene sentido.
     * Compara el resultado con un stream secuencial — deben ser iguales.
     * <p>
     * Operadores: parallelStream + flatMap + flatMap + mapToLong + sum
     * <p>
     * @return long total de reproducciones procesado en paralelo
     */
    public long getTotalReproductionsParallel() {
        return DBMusic.ARTISTS.parallelStream()
                .flatMap(artist -> artist.getAlbums().stream())
                .flatMap(album -> album.getSongs().stream())
                .mapToLong(Song::getReproductions)
                .sum();
    }
}