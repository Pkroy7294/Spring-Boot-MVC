package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

}
