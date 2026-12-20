package org.utsav.web.popcorn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.utsav.web.popcorn.entity.Movie;

import java.util.Optional;

@Repository
public interface IMovieRepository extends JpaRepository<Movie, Integer> {
    Optional<Movie> findByMovieName(String movieName);
}
