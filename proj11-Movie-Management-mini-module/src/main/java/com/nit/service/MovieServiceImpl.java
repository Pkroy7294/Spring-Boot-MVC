package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Movie;
import com.nit.repository.MovieRepository;

@Service
public class MovieServiceImpl implements MovieService {
	@Autowired
	MovieRepository repo ;

	 public Movie saveMovie(Movie movie) {
	        return repo.save(movie);
	    }

	    public List<Movie> getAllMovies() {
	        return repo.findAll();
	    }
}
