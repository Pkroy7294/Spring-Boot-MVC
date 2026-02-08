package com.nit.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nit.model.Movie;
import com.nit.service.MovieService;

import jakarta.validation.Valid;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;


    @GetMapping("/")
    public String home() {
        return "index";
    }


    @GetMapping("/movies")
    public String listMovies(@RequestParam(value = "query", required = false) String query, Model model) {
        model.addAttribute("movies", movieService.searchMovies(query));
        return "movie-list";
    }


    @GetMapping("/movies/add")
    public String showAddForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }


    @PostMapping("/movies/save")
    public String saveMovie(@Valid @ModelAttribute("movie") Movie movie, BindingResult result) {
        if (result.hasErrors()) {
            return "movie-form";
        }
        movieService.addMovie(movie);
        return "redirect:/movies";
    }


    @GetMapping("/movies/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            throw new RuntimeException("Movie ID " + id + " not found");
        }
        model.addAttribute("movie", movie);
        return "movie-form";
    }


    @GetMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable int id) {
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
}