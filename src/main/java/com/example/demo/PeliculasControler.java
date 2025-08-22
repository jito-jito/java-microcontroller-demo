package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class PeliculasControler {
    private final List<Pelicula> peliculas;

    public PeliculasControler() {
        this.peliculas = new ArrayList<>();
        peliculas.add(new Pelicula(1, "Inception", 2010, "Christopher Nolan", "Sci-Fi", "A thief who steals corporate secrets through the use of dream-sharing technology."));
        peliculas.add(new Pelicula(2, "The Godfather", 1972, "Francis Ford Coppola", "Crime", "The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son."));
    }

    @GetMapping("/peliculas")
    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    @GetMapping("/peliculas/{id}")
    public List<Pelicula> getPeliculaListById(@PathVariable int id) {
        return peliculas.stream()
                .filter(pelicula -> pelicula.getId() == id)
                .findFirst()
                .map(List::of)
                .orElseGet(ArrayList::new);
    }
}
