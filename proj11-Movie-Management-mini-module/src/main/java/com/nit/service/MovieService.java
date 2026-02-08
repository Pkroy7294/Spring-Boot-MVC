package com.nit.service;

import java.util.List;

import com.nit.entity.Movie;

public interface MovieService {
	public Movie saveMovie(Movie movie);

	public List<Movie> getAllMovies();
}
