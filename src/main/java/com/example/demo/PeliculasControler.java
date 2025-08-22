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
        peliculas.add(new Pelicula(3, "The Dark Knight", 2008, "Christopher Nolan", "Action", "When the menace known as the Joker emerges from his mysterious past, he wreaks havoc and chaos on the people of Gotham."));
        peliculas.add(new Pelicula(4, "Pulp Fiction", 1994, "Quentin Tarantino", "Crime", "The lives of two mob hitmen, a boxer, a gangster's wife, and a pair of diner bandits intertwine in four tales of violence and redemption."));
        peliculas.add(new Pelicula(5, "Fight Club", 1999, "David Fincher", "Drama", "An insomniac office worker forms an underground fight club with a soap salesman."));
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
