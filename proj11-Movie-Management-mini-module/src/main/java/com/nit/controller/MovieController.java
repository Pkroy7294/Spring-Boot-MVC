package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nit.entity.Movie;
import com.nit.service.MovieServiceImpl;

@Controller
@RequestMapping("/movie")
public class MovieController {
	@Autowired
	MovieServiceImpl service;

	@GetMapping("/add")
	public String add(Model model) {
		model.addAttribute("movie", new Movie());
		return "add_movie";
	}

	@PostMapping("/insert")
	public String insert(@ModelAttribute("movie") Movie movie, Model model) {
		service.saveMovie(movie);
		model.addAttribute("msg", "Movie saved sucessfully");
		return "success";
	}

	@GetMapping("/list")
	public String list(Model model) {
		model.addAttribute("movies", service.getAllMovies());
		return "movie_list";
	}

}
