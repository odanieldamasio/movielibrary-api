package com.odanieldamasio.movielibrary.repository;

import com.odanieldamasio.movielibrary.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
